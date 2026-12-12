package it.bettervanilla.core;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Shared configuration for the core and every installed sub-mod. All keys live in one file,
 * {@code config/bettervanilla/config.json}, the same file used by the monolithic 1.1.0 release.
 *
 * <p>Each sub-mod calls {@link #register(JsonObject)} from its initializer with its own defaults. The file is
 * rewritten with the merged result, unknown keys are kept, and a file that cannot be parsed is never overwritten.
 */
public final class BetterVanillaConfig {
    public static final Logger LOGGER = LoggerFactory.getLogger("BetterVanilla+/config");
    private static final String FILE_NAME = "bettervanilla/config.json";

    private static final JsonObject DEFAULTS = new JsonObject();
    private static JsonObject values = new JsonObject();
    private static boolean loaded;
    private static boolean writable = true;

    private BetterVanillaConfig() {}

    /** Adds defaults for keys owned by a module. Keys already registered by another module are ignored. */
    public static synchronized void register(JsonObject moduleDefaults) {
        for (Map.Entry<String, JsonElement> entry : moduleDefaults.entrySet()) {
            if (DEFAULTS.has(entry.getKey())) {
                LOGGER.warn("Config key '{}' is already registered; keeping the first default", entry.getKey());
                continue;
            }
            DEFAULTS.add(entry.getKey(), entry.getValue().deepCopy());
        }
        reload();
    }

    /** Loads the file and merges it with the registered defaults. Safe to call more than once. */
    public static synchronized void load() {
        reload();
    }

    private static void reload() {
        Path path = configPath();
        JsonObject stored = null;
        writable = true;
        if (Files.exists(path)) {
            try {
                stored = JsonParser.parseString(Files.readString(path, StandardCharsets.UTF_8)).getAsJsonObject();
            } catch (Exception error) {
                LOGGER.error("Invalid BetterVanilla config at {}; using defaults and leaving the file untouched", path, error);
                writable = false;
            }
        }
        List<String> rejected = new ArrayList<>();
        values = ConfigMerge.merge(DEFAULTS, stored, rejected);
        for (String key : rejected) {
            LOGGER.warn("Ignoring config key '{}' because its type does not match the default", key);
        }
        loaded = true;
        save();
    }

    public static synchronized void save() {
        if (!loaded || !writable) return;
        try {
            Path path = configPath();
            Files.createDirectories(path.getParent());
            Files.writeString(path, new GsonBuilder().setPrettyPrinting().create().toJson(values), StandardCharsets.UTF_8);
        } catch (Exception error) {
            LOGGER.error("Could not save BetterVanilla config", error);
        }
    }

    public static synchronized int number(String key, int min, int max) {
        ensureLoaded();
        JsonElement value = values.get(key);
        if (value == null || !value.isJsonPrimitive() || !value.getAsJsonPrimitive().isNumber()) {
            return min;
        }
        return Math.clamp(value.getAsInt(), min, max);
    }

    public static synchronized boolean enabled(String key) {
        ensureLoaded();
        JsonElement value = values.get(key);
        if (value == null || !value.isJsonPrimitive() || !value.getAsJsonPrimitive().isBoolean()) {
            return false;
        }
        return value.getAsBoolean();
    }

    public static synchronized String string(String key, String fallback) {
        ensureLoaded();
        JsonElement value = values.get(key);
        if (value != null && value.isJsonPrimitive() && value.getAsJsonPrimitive().isString()) {
            return value.getAsString();
        }
        return fallback;
    }

    /** Stores a boolean value and persists the file. Ignored when the existing file could not be parsed. */
    public static synchronized void setBoolean(String key, boolean value) {
        ensureLoaded();
        values.addProperty(key, value);
        save();
    }

    /** Stores a string value and persists the file. Ignored when the existing file could not be parsed. */
    public static synchronized void setString(String key, String value) {
        ensureLoaded();
        values.addProperty(key, value);
        save();
    }

    /** Stores a number value and persists the file. Ignored when the existing file could not be parsed. */
    public static synchronized void setInt(String key, int value) {
        ensureLoaded();
        values.addProperty(key, value);
        save();
    }

    /** Defaults of every registered key, in registration order. Used to build the settings screen. */
    public static synchronized Map<String, JsonElement> defaults() {
        Map<String, JsonElement> copy = new LinkedHashMap<>();
        for (Map.Entry<String, JsonElement> entry : DEFAULTS.entrySet()) {
            copy.put(entry.getKey(), entry.getValue().deepCopy());
        }
        return copy;
    }

    private static void ensureLoaded() {
        if (!loaded) reload();
    }

    private static Path configPath() {
        return FabricLoader.getInstance().getConfigDir().resolve(FILE_NAME);
    }
}
