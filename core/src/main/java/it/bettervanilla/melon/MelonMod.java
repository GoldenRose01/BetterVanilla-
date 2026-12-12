package it.bettervanilla.melon;

import com.google.gson.JsonObject;
import it.bettervanilla.core.BetterVanillaConfig;
import it.bettervanilla.core.CreativeTabItems;
import it.bettervanilla.core.command.FeatureCommands;
import it.bettervanilla.core.command.GameSetCommands;
import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Edible melon blocks ported from Nekoma's Fixed: a melon that is eaten one corner at a time, and a glistering
 * version that also heals. The vanilla melon block is left unchanged; these are separate blocks.
 */
public final class MelonMod implements ModInitializer {
    public static final String FEATURE = "melon_blocks";
    public static final String NAMESPACE = "bettervanilla";
    public static final String EDIBLE_MELON = "edible_melon";
    public static final String EDIBLE_GLISTERING_MELON = "edible_glistering_melon";

    @Override
    public void onInitialize() {
        JsonObject defaults = new JsonObject();
        defaults.addProperty(FEATURE, false);
        BetterVanillaConfig.register(defaults);
        GameSetCommands.addBranch(FEATURE, () -> FeatureCommands.toggle(FEATURE));

        registerMelon(EDIBLE_MELON, false);
        registerMelon(EDIBLE_GLISTERING_MELON, true);
    }

    private static void registerMelon(String path, boolean glistering) {
        Identifier id = Identifier.fromNamespaceAndPath(NAMESPACE, path);
        Block block = Registry.register(BuiltInRegistries.BLOCK, id, new EdibleMelonBlock(glistering, FEATURE,
                BlockBehaviour.Properties.ofFullCopy(Blocks.MELON).setId(ResourceKey.create(Registries.BLOCK, id))));
        Item.Properties itemProperties = new Item.Properties()
                .setId(ResourceKey.create(Registries.ITEM, id))
                .useBlockDescriptionPrefix();
        BlockItem item = new BlockItem(block, itemProperties) {
            @Override
            protected BlockState getPlacementState(BlockPlaceContext context) {
                return !context.getLevel().isClientSide() && !BetterVanillaConfig.enabled(FEATURE)
                        ? null : super.getPlacementState(context);
            }
        };
        Registry.register(BuiltInRegistries.ITEM, id, item);
        item.registerBlocks(Item.BY_BLOCK, item);
        CreativeTabItems.addTo("natural_blocks", item);
    }
}
