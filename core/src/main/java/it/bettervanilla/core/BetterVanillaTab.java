package it.bettervanilla.core;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

/** The single BetterVanilla+ creative tab. Every custom item and block is added here. */
public final class BetterVanillaTab {
    private static final List<Item> ITEMS = new ArrayList<>();

    private BetterVanillaTab() {
    }

    /** Lists these items in the BetterVanilla+ tab. Call during mod initialization, before the tab is built. */
    public static void add(Item... items) {
        for (Item item : items) {
            ITEMS.add(item);
        }
    }

    /** Registers the tab. Called once from {@link BetterVanillaCore} before the sub-mods add their items. */
    public static void register() {
        Identifier id = Identifier.fromNamespaceAndPath(BetterVanillaCore.MOD_ID, BetterVanillaCore.MOD_ID);
        ResourceKey<CreativeModeTab> key = ResourceKey.create(Registries.CREATIVE_MODE_TAB, id);
        CreativeModeTab tab = CreativeModeTab.builder(CreativeModeTab.Row.TOP, 7)
                .title(Component.translatable("itemGroup." + BetterVanillaCore.MOD_ID))
                .icon(() -> new ItemStack(BuiltInRegistries.ITEM.getValue(
                        Identifier.fromNamespaceAndPath(BetterVanillaCore.MOD_ID, "copper_elevator"))))
                .displayItems((parameters, output) -> ITEMS.forEach(item -> output.accept(item)))
                .build();
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, key, tab);
    }
}
