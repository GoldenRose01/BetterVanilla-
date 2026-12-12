package it.bettervanilla.glisteringmelon;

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

/** Placeable glistering melon block (melone luccicante piazzabile). */
public final class GlisteringMelonMod implements ModInitializer {
    public static final String FEATURE = "glistering_melon_block";
    private static final String NAMESPACE = "elevators";

    @Override
    public void onInitialize() {
        JsonObject defaults = new JsonObject();
        defaults.addProperty(FEATURE, false);
        BetterVanillaConfig.register(defaults);
        GameSetCommands.addBranch(FEATURE, () -> FeatureCommands.toggle(FEATURE));

        Identifier id = Identifier.fromNamespaceAndPath(NAMESPACE, FEATURE);
        Block melon = Registry.register(BuiltInRegistries.BLOCK, id, new Block(BlockBehaviour.Properties
                .ofFullCopy(Blocks.MELON)
                .setId(ResourceKey.create(Registries.BLOCK, id))));
        Item.Properties itemProperties = new Item.Properties()
                .setId(ResourceKey.create(Registries.ITEM, id))
                .useBlockDescriptionPrefix();
        BlockItem item = new BlockItem(melon, itemProperties) {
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
