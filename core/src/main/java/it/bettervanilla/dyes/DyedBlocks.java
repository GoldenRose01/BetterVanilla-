package it.bettervanilla.dyes;

import it.bettervanilla.core.BetterVanillaConfig;
import it.bettervanilla.core.CreativeTabItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CandleBlock;
import net.minecraft.world.level.block.CarpetBlock;
import net.minecraft.world.level.block.ConcretePowderBlock;
import net.minecraft.world.level.block.GlazedTerracottaBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.TransparentBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;

import java.util.HashMap;
import java.util.Map;

/**
 * Blocks for the four dyes (amber, aqua, crimson, indigo): wool, carpet, concrete, concrete powder,
 * glazed terracotta, stained glass, stained glass pane, froglight, candle, and bricks with slab, stairs and wall. The dyed brush paints any of them
 * in place, keeping the block's properties such as facing or half.
 */
public final class DyedBlocks {
    public static final String[] COLORS = {"amber", "aqua", "crimson", "indigo"};
    public static final String[] FAMILIES = {
            "wool", "carpet", "concrete", "concrete_powder", "glazed_terracotta",
            "stained_glass", "bricks", "brick_slab", "brick_stairs", "brick_wall", "stained_glass_pane", "froglight", "candle"};

    private static final Block[][] BLOCKS = new Block[FAMILIES.length][COLORS.length];
    private static final Map<Block, int[]> LOOKUP = new HashMap<>();

    private DyedBlocks() {}

    /** Registers every dyed block. Families are created in dependency order (concrete before powder, bricks before the rest). */
    public static void register() {
        for (int color = 0; color < COLORS.length; color++) {
            for (int family = 0; family < FAMILIES.length; family++) {
                Identifier id = Identifier.fromNamespaceAndPath(DyesMod.NAMESPACE, COLORS[color] + "_" + FAMILIES[family]);
                Block block = Registry.register(BuiltInRegistries.BLOCK, id, create(family, color, id));
                BLOCKS[family][color] = block;
                LOOKUP.put(block, new int[] {family, color});
                registerItem(block, id, family);
            }
        }
    }

    private static Block create(int family, int color, Identifier id) {
        BlockBehaviour.Properties props = null;
        Block block;
        switch (FAMILIES[family]) {
            case "wool" -> {
                props = BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.pick(DyeColor.WHITE));
                block = new Block(withId(props, id));
            }
            case "carpet" -> block = new CarpetBlock(withId(BlockBehaviour.Properties.ofFullCopy(Blocks.CARPET.pick(DyeColor.WHITE)), id));
            case "concrete" -> block = new Block(withId(BlockBehaviour.Properties.ofFullCopy(Blocks.CONCRETE.pick(DyeColor.WHITE)), id));
            case "concrete_powder" -> block = new ConcretePowderBlock(BLOCKS[2][color],
                    withId(BlockBehaviour.Properties.ofFullCopy(Blocks.CONCRETE_POWDER.pick(DyeColor.WHITE)), id));
            case "glazed_terracotta" -> block = new GlazedTerracottaBlock(
                    withId(BlockBehaviour.Properties.ofFullCopy(Blocks.GLAZED_TERRACOTTA.pick(DyeColor.WHITE)), id));
            case "stained_glass" -> block = new TransparentBlock(
                    withId(BlockBehaviour.Properties.ofFullCopy(Blocks.STAINED_GLASS.pick(DyeColor.WHITE)), id));
            case "bricks" -> block = new Block(withId(BlockBehaviour.Properties.ofFullCopy(Blocks.BRICKS), id));
            case "brick_slab" -> block = new SlabBlock(withId(BlockBehaviour.Properties.ofFullCopy(Blocks.BRICK_SLAB), id));
            case "brick_stairs" -> block = new StairBlock(BLOCKS[6][color].defaultBlockState(),
                    withId(BlockBehaviour.Properties.ofFullCopy(Blocks.BRICK_STAIRS), id));
            case "brick_wall" -> block = new WallBlock(withId(BlockBehaviour.Properties.ofFullCopy(Blocks.BRICK_WALL), id));
            case "stained_glass_pane" -> block = new DyedPaneBlock(withId(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS_PANE), id));
            case "froglight" -> block = new RotatedPillarBlock(withId(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.OCHRE_FROGLIGHT), id));
            case "candle" -> block = new CandleBlock(withId(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.CANDLE), id));
            default -> throw new IllegalStateException("Unknown dyed family " + FAMILIES[family]);
        }
        return block;
    }

    private static BlockBehaviour.Properties withId(BlockBehaviour.Properties props, Identifier id) {
        return props.setId(ResourceKey.create(Registries.BLOCK, id));
    }

    private static void registerItem(Block block, Identifier id, int family) {
        Item.Properties itemProperties = new Item.Properties()
                .setId(ResourceKey.create(Registries.ITEM, id))
                .useBlockDescriptionPrefix();
        BlockItem item = new BlockItem(block, itemProperties) {
            @Override
            protected BlockState getPlacementState(BlockPlaceContext context) {
                return !context.getLevel().isClientSide() && !BetterVanillaConfig.enabled(DyesMod.FEATURE)
                        ? null : super.getPlacementState(context);
            }
        };
        Registry.register(BuiltInRegistries.ITEM, id, item);
        item.registerBlocks(Item.BY_BLOCK, item);
        CreativeTabItems.addTo(FAMILIES[family].startsWith("brick") ? "building_blocks" : "colored_blocks", item);
    }

    /**
     * Paints a dyed block to the given colour, keeping its properties. Returns false when the block is not one of
     * the dyed blocks or already has that colour.
     */
    public static boolean paint(Level level, BlockPos pos, BlockState state, int color) {
        int[] info = LOOKUP.get(state.getBlock());
        if (info == null || info[1] == color) {
            return false;
        }
        BlockState next = BLOCKS[info[0]][color].defaultBlockState();
        for (Property<?> property : state.getProperties()) {
            if (next.hasProperty(property)) {
                next = copy(next, state, property);
            }
        }
        level.setBlock(pos, next, Block.UPDATE_ALL);
        return true;
    }

    private static <T extends Comparable<T>> BlockState copy(BlockState to, BlockState from, Property<T> property) {
        return to.setValue(property, from.getValue(property));
    }
}
