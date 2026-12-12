package it.bettervanilla.underwatertorch;

import com.google.gson.JsonObject;
import it.bettervanilla.core.BetterVanillaConfig;
import it.bettervanilla.core.CreativeTabItems;
import it.bettervanilla.core.command.FeatureCommands;
import it.bettervanilla.core.command.GameSetCommands;
import net.fabricmc.api.ModInitializer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.StandingAndWallBlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.TorchBlock;
import net.minecraft.world.level.block.WallTorchBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;

/** Waterproof glow torch (torcia subacquea). Stays lit under water; crafted from glow ink sac and stick. */
public final class UnderwaterTorchMod implements ModInitializer {
    public static final String FEATURE = "glow_torch";
    private static final String NAMESPACE = "elevators";
    private static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;

    @Override
    public void onInitialize() {
        JsonObject defaults = new JsonObject();
        defaults.addProperty(FEATURE, false);
        BetterVanillaConfig.register(defaults);
        GameSetCommands.addBranch(FEATURE, () -> FeatureCommands.toggle(FEATURE));

        Block torch = block(FEATURE, new GlowTorch(torchProperties(FEATURE, Blocks.TORCH)));
        Block wall = block("wall_" + FEATURE, new WallGlowTorch(
                torchProperties("wall_" + FEATURE, Blocks.WALL_TORCH).overrideLootTable(torch.getLootTable())));
        item(FEATURE, new StandingAndWallBlockItem(torch, wall, Direction.DOWN, itemProperties(FEATURE)) {
            @Override
            protected BlockState getPlacementState(BlockPlaceContext context) {
                return !context.getLevel().isClientSide() && !BetterVanillaConfig.enabled(FEATURE)
                        ? null : super.getPlacementState(context);
            }
        });
        CreativeTabItems.addTo("functional_blocks", torch.asItem());
    }

    private static BlockBehaviour.Properties torchProperties(String name, Block base) {
        return BlockBehaviour.Properties.ofFullCopy(base)
                .setId(ResourceKey.create(Registries.BLOCK, id(name)))
                .lightLevel(state -> state.getValue(WATERLOGGED) ? 14 : 9);
    }

    private static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(NAMESPACE, path);
    }

    private static Block block(String name, Block block) {
        return Registry.register(BuiltInRegistries.BLOCK, id(name), block);
    }

    private static Item.Properties itemProperties(String name) {
        return new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id(name))).useBlockDescriptionPrefix();
    }

    private static void item(String name, BlockItem item) {
        Registry.register(BuiltInRegistries.ITEM, id(name), item);
        item.registerBlocks(Item.BY_BLOCK, item);
    }

    private static BlockState waterlog(BlockState state, BlockPlaceContext context) {
        return state == null ? null : state.setValue(WATERLOGGED,
                context.getLevel().getFluidState(context.getClickedPos()).is(FluidTags.WATER));
    }

    private static void scheduleWater(BlockState state, ScheduledTickAccess ticks, BlockPos pos, LevelReader level) {
        if (state.getValue(WATERLOGGED)) {
            ticks.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }
    }

    private static final class GlowTorch extends TorchBlock implements SimpleWaterloggedBlock {
        private GlowTorch(Properties properties) {
            super(ParticleTypes.GLOW, properties);
            registerDefaultState(defaultBlockState().setValue(WATERLOGGED, false));
        }

        @Override
        protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
            super.createBlockStateDefinition(builder);
            builder.add(WATERLOGGED);
        }

        @Override
        public BlockState getStateForPlacement(BlockPlaceContext context) {
            return waterlog(super.getStateForPlacement(context), context);
        }

        @Override
        protected FluidState getFluidState(BlockState state) {
            return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource() : super.getFluidState(state);
        }

        @Override
        protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks,
                                         BlockPos pos, Direction direction, BlockPos neighbor,
                                         BlockState neighborState, RandomSource random) {
            scheduleWater(state, ticks, pos, level);
            return super.updateShape(state, level, ticks, pos, direction, neighbor, neighborState, random);
        }
    }

    private static final class WallGlowTorch extends WallTorchBlock implements SimpleWaterloggedBlock {
        private WallGlowTorch(Properties properties) {
            super(ParticleTypes.GLOW, properties);
            registerDefaultState(defaultBlockState().setValue(WATERLOGGED, false));
        }

        @Override
        protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
            super.createBlockStateDefinition(builder);
            builder.add(WATERLOGGED);
        }

        @Override
        public BlockState getStateForPlacement(BlockPlaceContext context) {
            return waterlog(super.getStateForPlacement(context), context);
        }

        @Override
        protected FluidState getFluidState(BlockState state) {
            return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource() : super.getFluidState(state);
        }

        @Override
        protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks,
                                         BlockPos pos, Direction direction, BlockPos neighbor,
                                         BlockState neighborState, RandomSource random) {
            scheduleWater(state, ticks, pos, level);
            return super.updateShape(state, level, ticks, pos, direction, neighbor, neighborState, random);
        }
    }
}
