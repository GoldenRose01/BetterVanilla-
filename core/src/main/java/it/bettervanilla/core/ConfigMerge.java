package it.bettervanilla.core;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

import java.util.List;
import java.util.Map;

/**
 * Pure merge rules for BetterVanilla+ config files, kept free of Fabric/Minecraft types so they can be unit-tested.
 *
 * <ul>
 *   <li>Every registered default is present in the result.</li>
 *   <li>A stored value replaces a default only when its JSON type matches the default; otherwise the key is reported
 *       as rejected and the default is kept.</li>
 *   <li>Stored keys that no installed module knows about are preserved, so disabling or removing a sub-mod never
 *       deletes its settings.</li>
 * </ul>
 */
public final class ConfigMerge {
    private ConfigMerge() {}

    public static JsonObject merge(JsonObject defaults, JsonObject stored, List<String> rejected) {
        JsonObject result = new JsonObject();
        for (Map.Entry<String, JsonElement> entry : defaults.entrySet()) {
            result.add(entry.getKey(), entry.getValue().deepCopy());
        }
        if (stored == null) return result;
        for (Map.Entry<String, JsonElement> entry : stored.entrySet()) {
            String key = entry.getKey();
            JsonElement value = entry.getValue();
            if (!defaults.has(key)) {
                result.add(key, value.deepCopy());
            } else if (isCompatible(defaults.get(key), value)) {
                result.add(key, value.deepCopy());
            } else {
                rejected.add(key);
            }
        }
        return result;
    }

    static boolean isCompatible(JsonElement baseline, JsonElement value) {
        if (!baseline.isJsonPrimitive() || !value.isJsonPrimitive()) return false;
        JsonPrimitive expected = baseline.getAsJsonPrimitive();
        JsonPrimitive actual = value.getAsJsonPrimitive();
        return (expected.isBoolean() && actual.isBoolean())
                || (expected.isNumber() && actual.isNumber())
                || (expected.isString() && actual.isString());
    }
}
