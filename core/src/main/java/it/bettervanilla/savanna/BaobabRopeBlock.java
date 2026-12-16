package it.bettervanilla.savanna;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.ScheduledTickAccess;

/**
 * A rope hanging from a baobab fruit. It is in the vanilla climbable tag, so it can be climbed like scaffolding. It
 * breaks as soon as the block above it is no longer a fruit or another rope, so removing the fruit removes its rope.
 */
public final class BaobabRopeBlock extends Block {
    public BaobabRopeBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos,
            Direction direction, BlockPos neighborPos, BlockState neighborState, RandomSource random) {
        if (direction == Direction.UP
                && !neighborState.is(SavannaMod.BAOBAB_FRUIT) && !neighborState.is(SavannaMod.BAOBAB_ROPE)) {
            return Blocks.AIR.defaultBlockState();
        }
        return super.updateShape(state, level, ticks, pos, direction, neighborPos, neighborState, random);
    }
}
