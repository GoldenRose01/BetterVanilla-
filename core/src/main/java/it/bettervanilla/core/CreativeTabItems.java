package it.bettervanilla.core;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;

/** Adds BetterVanilla+ items to a vanilla creative tab, so they can be found in the creative inventory. */
public final class CreativeTabItems {
    private CreativeTabItems() {
    }

    /**
     * @param vanillaTab vanilla tab id, e.g. {@code "ingredients"}, {@code "functional_blocks"}
     * @param items      items to list in that tab
     */
    public static void addTo(String vanillaTab, Item... items) {
        ResourceKey<CreativeModeTab> key = ResourceKey.create(Registries.CREATIVE_MODE_TAB,
                Identifier.fromNamespaceAndPath("minecraft", vanillaTab));
        CreativeModeTabEvents.modifyOutputEvent(key).register(output -> {
            for (Item item : items) {
                output.accept(item);
            }
        });
    }
}
