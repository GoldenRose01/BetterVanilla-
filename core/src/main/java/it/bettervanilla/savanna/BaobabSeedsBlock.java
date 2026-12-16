package it.bettervanilla.savanna;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.ScheduledTickAccess;

/**
 * Baobab seeds placed under baobab leaves. After a while they grow a new baobab fruit in the same place. They fall
 * off when the leaves above are gone.
 */
public final class BaobabSeedsBlock extends Block {
    /** One chance in this many per random tick to grow the fruit. */
    private static final int GROW_CHANCE = 4;

    public BaobabSeedsBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return level.getBlockState(pos.above()).is(SavannaMod.BAOBAB_LEAVES);
    }

    @Override
    public boolean isRandomlyTicking(BlockState state) {
        return true;
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (random.nextInt(GROW_CHANCE) == 0 && level.getBlockState(pos.above()).is(SavannaMod.BAOBAB_LEAVES)) {
            level.setBlockAndUpdate(pos, SavannaMod.BAOBAB_FRUIT.defaultBlockState());
        }
    }

    @Override
    protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos,
            Direction direction, BlockPos neighborPos, BlockState neighborState, RandomSource random) {
        if (direction == Direction.UP && !neighborState.is(SavannaMod.BAOBAB_LEAVES)) {
            return net.minecraft.world.level.block.Blocks.AIR.defaultBlockState();
        }
        return super.updateShape(state, level, ticks, pos, direction, neighborPos, neighborState, random);
    }
}
