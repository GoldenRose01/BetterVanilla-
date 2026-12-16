package it.bettervanilla.savanna;

import it.bettervanilla.core.BetterVanillaConfig;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;

/** Baobab leaves. Their random tick, besides the vanilla leaf decay, can hang a baobab fruit from the underside. */
public final class BaobabLeavesBlock extends LeavesBlock {
    /** One chance in this many per random tick to hang a fruit under an empty spot. */
    private static final int FRUIT_CHANCE = 8;

    public BaobabLeavesBlock(Optional<net.minecraft.world.level.block.sounds.AmbientLeavesBlockSoundPlayer> sounds,
            BlockBehaviour.Properties properties) {
        super(sounds, properties);
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        super.randomTick(state, level, pos, random);
        BlockPos below = pos.below();
        if (BetterVanillaConfig.enabled(SavannaMod.FEATURE) && random.nextInt(FRUIT_CHANCE) == 0
                && level.getBlockState(below).isAir()) {
            level.setBlockAndUpdate(below, SavannaMod.BAOBAB_FRUIT.defaultBlockState());
        }
    }
}
