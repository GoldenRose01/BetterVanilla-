package it.bettervanilla.treecut.client;

import it.bettervanilla.core.BetterVanillaConfig;
import it.bettervanilla.treecut.TreeCutSettings;
import it.bettervanilla.treecut.TreeCutMode;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class TreeCutClothConfigScreen {
    private TreeCutClothConfigScreen() {}

    public static Screen create(Screen parent) {
        ConfigBuilder builder = ConfigBuilder.create()
                .setParentScreen(parent)
                .setTitle(Component.literal("BetterVanilla+ Settings"));

        ConfigCategory general = builder.getOrCreateCategory(Component.literal("General"));
        ConfigEntryBuilder entries = builder.entryBuilder();

        general.addEntry(entries.startEnumSelector(
                Component.literal("Tree Cut Mode"),
                TreeCutMode.class,
                TreeCutSettings.getMode()
        )
                .setDefaultValue(TreeCutMode.FELL)
                .setTooltip(Component.literal("off: Vanilla break\nfell: Single log cut with tree falling log by log\nchop: Break the whole tree"))
                .setSaveConsumer(TreeCutSettings::setMode)
                .build());

        builder.setSavingRunnable(BetterVanillaConfig::save);
        return builder.build();
    }
}
