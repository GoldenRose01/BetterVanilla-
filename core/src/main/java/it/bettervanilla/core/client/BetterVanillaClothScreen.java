package it.bettervanilla.core.client;

import it.bettervanilla.core.BetterVanillaConfig;
import it.bettervanilla.treecut.TreeCutMode;
import it.bettervanilla.treecut.TreeCutSettings;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;

import com.google.gson.JsonElement;

import java.util.Locale;
import java.util.Map;

/**
 * Cloth Config screen for the whole BetterVanilla+ config. Built from the registered defaults, so every module
 * that registers keys shows up here without changes: switches go to "Features", numbers and text to "Settings".
 *
 * <p>Each entry shows a hover description taken from the lang key {@code bettervanilla.feature.<key>.tooltip}.
 * A key without a translation gets {@link #GENERIC_TOOLTIP_KEY} instead, so new keys always show some text.
 */
public final class BetterVanillaClothScreen {
    private static final String TREE_CUT_KEY = TreeCutSettings.KEY;
    private static final String TOOLTIP_KEY_FORMAT = "bettervanilla.feature.%s.tooltip";
    private static final String GENERIC_TOOLTIP_KEY = "bettervanilla.feature.generic.tooltip";

    private BetterVanillaClothScreen() {}

    public static Screen create(Screen parent) {
        ConfigBuilder builder = ConfigBuilder.create()
                .setParentScreen(parent)
                .setTitle(Component.literal("BetterVanilla+ Settings"))
                .setSavingRunnable(BetterVanillaConfig::save);
        ConfigEntryBuilder entries = builder.entryBuilder();
        ConfigCategory features = builder.getOrCreateCategory(Component.literal("Features"));
        ConfigCategory settings = builder.getOrCreateCategory(Component.literal("Settings"));

        settings.addEntry(entries.startEnumSelector(Component.literal("Tree cut mode"), TreeCutMode.class,
                        TreeCutSettings.getMode())
                .setDefaultValue(TreeCutMode.FELL)
                .setSaveConsumer(TreeCutSettings::setMode)
                .setTooltip(tooltip(TREE_CUT_KEY))
                .build());

        for (Map.Entry<String, JsonElement> entry : BetterVanillaConfig.defaults().entrySet()) {
            String key = entry.getKey();
            if (key.equals(TREE_CUT_KEY)) continue;
            JsonElement value = entry.getValue();
            if (!value.isJsonPrimitive()) continue;
            String label = label(key);

            if (value.getAsJsonPrimitive().isBoolean()) {
                features.addEntry(entries.startBooleanToggle(Component.literal(label),
                                BetterVanillaConfig.enabled(key))
                        .setDefaultValue(value.getAsBoolean())
                        .setSaveConsumer(v -> BetterVanillaConfig.setBoolean(key, v))
                        .setTooltip(tooltip(key))
                        .build());
            } else if (value.getAsJsonPrimitive().isNumber()) {
                settings.addEntry(entries.startIntField(Component.literal(label),
                                BetterVanillaConfig.number(key, Integer.MIN_VALUE, Integer.MAX_VALUE))
                        .setDefaultValue(value.getAsInt())
                        .setSaveConsumer(v -> BetterVanillaConfig.setInt(key, v))
                        .setTooltip(tooltip(key))
                        .build());
            } else if (value.getAsJsonPrimitive().isString()) {
                settings.addEntry(entries.startStrField(Component.literal(label),
                                BetterVanillaConfig.string(key, value.getAsString()))
                        .setDefaultValue(value.getAsString())
                        .setSaveConsumer(v -> BetterVanillaConfig.setString(key, v))
                        .setTooltip(tooltip(key))
                        .build());
            }
        }

        return builder.build();
    }

    /** Hover text for a config key: its translation when one exists, otherwise the generic text. */
    static Component tooltip(String key) {
        String translationKey = String.format(Locale.ROOT, TOOLTIP_KEY_FORMAT, key);
        if (Language.getInstance().has(translationKey)) {
            return Component.translatable(translationKey);
        }
        return Component.translatable(GENERIC_TOOLTIP_KEY);
    }

    /** "beaconEnabled" becomes "Beacon enabled", "training_dummy" becomes "Training dummy". */
    static String label(String key) {
        String spaced = key.replace('_', ' ')
                .replaceAll("([a-z0-9])([A-Z])", "$1 $2")
                .toLowerCase(Locale.ROOT)
                .trim();
        return spaced.isEmpty() ? key : Character.toUpperCase(spaced.charAt(0)) + spaced.substring(1);
    }
}
