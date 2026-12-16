package it.bettervanilla.savanna;

import com.google.gson.JsonObject;
import java.util.Optional;
import it.bettervanilla.core.BetterVanillaConfig;
import it.bettervanilla.core.CreativeTabItems;
import it.bettervanilla.core.command.FeatureCommands;
import it.bettervanilla.core.command.GameSetCommands;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.world.entity.EntityType;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Baobab wood from Nekoma's Fixed: logs, stripped logs, planks, stairs, slab, fence and leaves. Logs craft into
 * planks, so the baobab set fits the normal wood set. The sapling, tree, fruit, rope and seeds are included; termites and hollow logs are not yet. Everything is gated by the "savanna" switch.
 */
public final class SavannaMod implements ModInitializer {
    public static final String FEATURE = "savanna";
    private static final String NAMESPACE = "bettervanilla";

    /** The wide baobab tree, a configured feature from data/bettervanilla/worldgen/feature/baobab.json. */
    private static final ResourceKey<Feature> BAOBAB_TREE = ResourceKey.create(Registries.FEATURE,
            Identifier.fromNamespaceAndPath(NAMESPACE, "baobab"));
    /** Its placement, used by the biome modification below. */
    private static final ResourceKey<PlacedFeature> TERMITE_MOUND_PLACED = ResourceKey.create(Registries.PLACED_FEATURE,
            Identifier.fromNamespaceAndPath(NAMESPACE, "termite_mound"));
    private static final ResourceKey<PlacedFeature> BAOBAB_PLACED = ResourceKey.create(Registries.PLACED_FEATURE,
            Identifier.fromNamespaceAndPath(NAMESPACE, "baobab"));
    /** Blocks used by the leaves, fruit and rope. Set during startup. */
    public static Block BAOBAB_LEAVES;
    public static Block BAOBAB_FRUIT;
    public static Block BAOBAB_ROPE;
    public static Block BAOBAB_SEEDS;
    public static Block TERMITE_MOUND;
    public static Block HOLLOW_LOG;

    /** Grows the sapling into the baobab tree. */
    private static final TreeGrower BAOBAB_GROWER = new TreeGrower(WeightedList.of(BAOBAB_TREE),
            WeightedList.of(), WeightedList.of(), BAOBAB_TREE);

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
        BAOBAB_LEAVES = register("baobab_leaves", new BaobabLeavesBlock(Optional.empty(), withId(
                BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES), "baobab_leaves")), "natural_blocks");
        BAOBAB_FRUIT = registerUnplaceable("baobab_fruit", new BaobabFruitBlock(withId(
                BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES).noCollision(), "baobab_fruit")));
        BAOBAB_ROPE = registerUnplaceable("baobab_rope", new BaobabRopeBlock(withId(
                BlockBehaviour.Properties.ofFullCopy(Blocks.VINE), "baobab_rope")));
        BAOBAB_SEEDS = register("baobab_seeds", new BaobabSeedsBlock(withId(
                BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES).noCollision(), "baobab_seeds")), "natural_blocks");
        register("baobab_sapling", new SaplingBlock(BAOBAB_GROWER, withId(
                BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING), "baobab_sapling")), "natural_blocks");
        HOLLOW_LOG = registerUnplaceable("hollow_log", new RotatedPillarBlock(withId(
                BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG), "hollow_log")));
        TERMITE_MOUND = register("termite_mound", new TermiteMoundBlock(withId(
                BlockBehaviour.Properties.ofFullCopy(Blocks.DIRT), "termite_mound")), "natural_blocks");
        EntityType<Termite> termite = Termite.register();
        FabricDefaultAttributeRegistry.register(termite, Termite.createAttributes());

        // Baobabs grow in savanna biomes only, and only while the switch is on at startup.
        if (BetterVanillaConfig.enabled(FEATURE)) {
            BiomeModifications.addFeature(
                    BiomeSelectors.includeByKey(Biomes.SAVANNA, Biomes.SAVANNA_PLATEAU, Biomes.WINDSWEPT_SAVANNA),
                    GenerationStep.Decoration.VEGETAL_DECORATION, BAOBAB_PLACED);
            BiomeModifications.addFeature(
                    BiomeSelectors.includeByKey(Biomes.SAVANNA, Biomes.SAVANNA_PLATEAU, Biomes.WINDSWEPT_SAVANNA,
                            Biomes.DESERT),
                    GenerationStep.Decoration.VEGETAL_DECORATION, TERMITE_MOUND_PLACED);
        }
    }

    private static BlockBehaviour.Properties withId(BlockBehaviour.Properties props, String path) {
        Identifier id = Identifier.fromNamespaceAndPath(NAMESPACE, path);
        return props.setId(ResourceKey.create(Registries.BLOCK, id));
    }

    /** A block with no item: fruit and rope only come from the tree itself. */
    private static Block registerUnplaceable(String path, Block block) {
        Identifier id = Identifier.fromNamespaceAndPath(NAMESPACE, path);
        return Registry.register(BuiltInRegistries.BLOCK, id, block);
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
