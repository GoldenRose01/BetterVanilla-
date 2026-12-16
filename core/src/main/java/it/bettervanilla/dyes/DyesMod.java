package it.bettervanilla.dyes;

import it.bettervanilla.core.CreativeTabItems;
import com.google.gson.JsonObject;
import it.bettervanilla.core.BetterVanillaConfig;
import it.bettervanilla.core.BetterVanillaTab;
import it.bettervanilla.core.command.FeatureCommands;
import it.bettervanilla.core.command.GameSetCommands;
import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.HolderSet;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.BundleItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.BundleContents;

/**
 * Four additional dyes from Nekoma's Fixed: amber, aqua, crimson and indigo. Crimson was called maroon in Nekoma's.
 * Items are always registered; crafting, placement and painting are gated by the "dyes" switch.
 */
public final class DyesMod implements ModInitializer {
    public static final String FEATURE = "dyes";
    public static final String NAMESPACE = "bettervanilla";

    @Override
    public void onInitialize() {
        JsonObject defaults = new JsonObject();
        defaults.addProperty(FEATURE, false);
        BetterVanillaConfig.register(defaults);
        GameSetCommands.addBranch(FEATURE, () -> FeatureCommands.toggle(FEATURE));

        Item[] dyes = new Item[DyedBlocks.COLORS.length];
        for (int i = 0; i < DyedBlocks.COLORS.length; i++) {
            Identifier id = Identifier.fromNamespaceAndPath(NAMESPACE, DyedBlocks.COLORS[i] + "_dye");
            dyes[i] = Registry.register(BuiltInRegistries.ITEM, id,
                    new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id))));
        }
        CreativeTabItems.addTo("ingredients", dyes);

        DyedBlocks.register();

        for (int i = 0; i < DyedBlocks.COLORS.length; i++) {
            int color = i;
            Identifier id = Identifier.fromNamespaceAndPath(NAMESPACE, DyedBlocks.COLORS[i] + "_dyed_brush");
            DyedBrushItem brush = Registry.register(BuiltInRegistries.ITEM, id,
                    new DyedBrushItem(color, DyedBrushItem.properties(color,
                            new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id)))));
            CreativeTabItems.addTo("tools_and_utilities", brush);
        }

        for (int i = 0; i < DyedBlocks.COLORS.length; i++) {
            Identifier boxId = Identifier.fromNamespaceAndPath(NAMESPACE, DyedBlocks.COLORS[i] + "_shulker_box");
            Block box = Registry.register(BuiltInRegistries.BLOCK, boxId, new DyedShulkerBoxBlock(i,
                    BlockBehaviour.Properties.ofFullCopy(Blocks.SHULKER_BOX).setId(ResourceKey.create(Registries.BLOCK, boxId))));
            BlockItem boxItem = new BlockItem(box, new Item.Properties().setId(ResourceKey.create(Registries.ITEM, boxId))
                    .useBlockDescriptionPrefix());
            Registry.register(BuiltInRegistries.ITEM, boxId, boxItem);
            boxItem.registerBlocks(Item.BY_BLOCK, boxItem);
            CreativeTabItems.addTo("colored_blocks", boxItem);
        }

        for (int i = 0; i < DyedBlocks.COLORS.length; i++) {
            Identifier bedId = Identifier.fromNamespaceAndPath(NAMESPACE, DyedBlocks.COLORS[i] + "_bed");
            Block bed = Registry.register(BuiltInRegistries.BLOCK, bedId, new DyedBedBlock(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.BED.pick(DyeColor.WHITE)).setId(ResourceKey.create(Registries.BLOCK, bedId))));
            BlockItem bedItem = new BlockItem(bed, new Item.Properties().setId(ResourceKey.create(Registries.ITEM, bedId))
                    .useBlockDescriptionPrefix());
            Registry.register(BuiltInRegistries.ITEM, bedId, bedItem);
            bedItem.registerBlocks(Item.BY_BLOCK, bedItem);
            CreativeTabItems.addTo("colored_blocks", bedItem);
        }

        // Harnesses for the happy ghast: an equipment asset per colour with its own layer texture.
        HolderSet<EntityType<?>> happyGhast = HolderSet.direct(
                BuiltInRegistries.ENTITY_TYPE.get(Identifier.withDefaultNamespace("happy_ghast")).orElseThrow());
        for (int i = 0; i < DyedBlocks.COLORS.length; i++) {
            Identifier id = Identifier.fromNamespaceAndPath(NAMESPACE, DyedBlocks.COLORS[i] + "_harness");
            Equippable equippable = Equippable.builder(EquipmentSlot.BODY)
                    .setAsset(ResourceKey.create(EquipmentAssets.ROOT_ID, id))
                    .setAllowedEntities(happyGhast)
                    .build();
            Item harness = Registry.register(BuiltInRegistries.ITEM, id,
                    new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id)).stacksTo(1)
                            .component(DataComponents.EQUIPPABLE, equippable)));
            CreativeTabItems.addTo("tools_and_utilities", harness);
        }

        for (int i = 0; i < DyedBlocks.COLORS.length; i++) {
            Identifier id = Identifier.fromNamespaceAndPath(NAMESPACE, DyedBlocks.COLORS[i] + "_bundle");
            Item bundle = Registry.register(BuiltInRegistries.ITEM, id,
                    new BundleItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id))
                            .stacksTo(1).component(DataComponents.BUNDLE_CONTENTS, BundleContents.EMPTY)));
            CreativeTabItems.addTo("tools_and_utilities", bundle);
        }
    }
}
