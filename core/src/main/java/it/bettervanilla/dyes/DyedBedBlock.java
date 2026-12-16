package it.bettervanilla.dyes;

import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

/**
 * A bed in one of the four dyes. In 26.4 beds have no block entity: both halves are drawn from block states, so the
 * dyed bed only needs its own block states and textures. The DyeColor passed to the base class is only used for
 * map colour and the item colour fallback, so white is used here.
 */
public final class DyedBedBlock extends BedBlock {
    public DyedBedBlock(BlockBehaviour.Properties properties) {
        super(DyeColor.WHITE, properties);
    }
}
