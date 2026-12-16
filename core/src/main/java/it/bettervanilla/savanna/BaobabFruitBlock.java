package it.bettervanilla.savanna;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.state.BlockBehaviour;

/**
 * A baobab fruit hanging under baobab leaves. It ripens through four ages; when ripe it lowers a rope of up to
 * {@link #ROPE_LENGTH} blocks through the air below it. The fruit falls off when the leaves above are gone.
 */
public final class BaobabFruitBlock extends Block {
    public static final IntegerProperty AGE = IntegerProperty.create("age", 0, 3);
    public static final int ROPE_LENGTH = 8;

    public BaobabFruitBlock(BlockBehaviour.Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(AGE, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(AGE);
    }

    @Override
    public boolean isRandomlyTicking(BlockState state) {
        return true;
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        int age = state.getValue(AGE);
        if (age < 3) {
            if (random.nextInt(3) == 0) {
                level.setBlockAndUpdate(pos, state.setValue(AGE, age + 1));
            }
            return;
        }
        // Ripe: lower the rope through air, up to the rope length, once.
        BlockPos.MutableBlockPos cursor = pos.mutable().move(Direction.DOWN);
        for (int i = 0; i < ROPE_LENGTH && level.getBlockState(cursor).isAir(); i++) {
            level.setBlockAndUpdate(cursor, SavannaMod.BAOBAB_ROPE.defaultBlockState());
            cursor.move(Direction.DOWN);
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
