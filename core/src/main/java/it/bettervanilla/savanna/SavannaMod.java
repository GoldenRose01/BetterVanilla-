package it.bettervanilla.savanna;

import com.google.gson.JsonObject;
import java.util.Optional;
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
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Baobab wood from Nekoma's Fixed: logs, stripped logs, planks, stairs, slab, fence and leaves. Logs craft into
 * planks, so the baobab set fits the normal wood set. The sapling, tree, fruit, termites and hollow logs are not
 * included yet. Everything is gated by the "savanna" switch.
 */
public final class SavannaMod implements ModInitializer {
    public static final String FEATURE = "savanna";
    private static final String NAMESPACE = "bettervanilla";

    @Override
    public void onInitialize() {
        JsonObject defaults = new JsonObject();
        defaults.addProperty(FEATURE, false);
        BetterVanillaConfig.register(defaults);
        GameSetCommands.addBranch(FEATURE, () -> FeatureCommands.toggle(FEATURE));

        Block log = register("baobab_log", new RotatedPillarBlock(withId(
                BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG), "baobab_log")), "natural_blocks");
        register("stripped_baobab_log", new RotatedPillarBlock(withId(
                BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_LOG), "stripped_baobab_log")), "natural_blocks");
        Block planks = register("baobab_planks", new Block(withId(
                BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS), "baobab_planks")), "building_blocks");
        register("baobab_stairs", new StairBlock(planks.defaultBlockState(), withId(
                BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_STAIRS), "baobab_stairs")), "building_blocks");
        register("baobab_slab", new SlabBlock(withId(
                BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SLAB), "baobab_slab")), "building_blocks");
        register("baobab_fence", new FenceBlock(withId(
                BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_FENCE), "baobab_fence")), "building_blocks");
        register("baobab_leaves", new LeavesBlock(Optional.empty(), withId(
                BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES), "baobab_leaves")), "natural_blocks");
    }

    private static BlockBehaviour.Properties withId(BlockBehaviour.Properties props, String path) {
        Identifier id = Identifier.fromNamespaceAndPath(NAMESPACE, path);
        return props.setId(ResourceKey.create(Registries.BLOCK, id));
    }

    private static Block register(String path, Block block, String tab) {
        Identifier id = Identifier.fromNamespaceAndPath(NAMESPACE, path);
        Registry.register(BuiltInRegistries.BLOCK, id, block);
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
        CreativeTabItems.addTo(tab, item);
        return block;
    }
}
