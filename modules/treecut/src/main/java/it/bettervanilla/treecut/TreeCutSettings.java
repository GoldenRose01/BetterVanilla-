package it.bettervanilla.treecut;

import it.bettervanilla.core.BetterVanillaConfig;

/** Reads and writes the {@code treecut} key of the shared BetterVanilla+ config. */
public final class TreeCutSettings {
    public static final String KEY = "treecut";

    private TreeCutSettings() {}

    public static TreeCutMode getMode() {
        return TreeCutMode.fromString(BetterVanillaConfig.string(KEY, "fell"));
    }

    public static void setMode(TreeCutMode mode) {
        BetterVanillaConfig.setString(KEY, mode.getId());
    }
}
