package it.bettervanilla.savanna;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.ScheduledTickAccess;

/**
 * A termite mound: a solid clay block that sits on the ground. Its termites (not included yet) would hollow out
 * logs next to it; for now a random tick turns a neighbouring log into a hollow log.
 */
public final class TermiteMoundBlock extends Block {
    /** One chance in this many per random tick to hollow a neighbouring log. */
    private static final int HOLLOW_CHANCE = 8;

    public TermiteMoundBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        BlockPos below = pos.below();
        return level.getBlockState(below).isFaceSturdy(level, below, Direction.UP);
    }

    @Override
    public boolean isRandomlyTicking(BlockState state) {
        return true;
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (random.nextInt(HOLLOW_CHANCE) != 0) {
            return;
        }
        BlockPos target = pos.relative(Direction.Plane.HORIZONTAL.getRandomDirection(random));
        BlockState log = level.getBlockState(target);
        if (log.is(BlockTags.LOGS) && log.hasProperty(RotatedPillarBlock.AXIS)) {
            level.setBlockAndUpdate(target, SavannaMod.HOLLOW_LOG.defaultBlockState()
                    .setValue(RotatedPillarBlock.AXIS, log.getValue(RotatedPillarBlock.AXIS)));
        }
    }

    @Override
    protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos,
            Direction direction, BlockPos neighborPos, BlockState neighborState, RandomSource random) {
        if (direction == Direction.DOWN && !canSurvive(state, level, pos)) {
            return Blocks.AIR.defaultBlockState();
        }
        return super.updateShape(state, level, ticks, pos, direction, neighborPos, neighborState, random);
    }
}
