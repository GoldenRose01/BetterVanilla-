package it.bettervanilla.core;

import net.minecraft.world.item.Item;

/** Adds BetterVanilla+ items to a vanilla creative tab, so they can be found in the creative inventory. */
public final class CreativeTabItems {
    private CreativeTabItems() {
    }

    /**
     * Lists the items in the single BetterVanilla+ creative tab. The vanilla tab id is kept for call-site
     * readability and is ignored: every BetterVanilla+ item lives in one tab.
     *
     * @param vanillaTab vanilla tab id (unused)
     * @param items      items to list
     */
    public static void addTo(String vanillaTab, Item... items) {
        BetterVanillaTab.add(items);
    }
}
