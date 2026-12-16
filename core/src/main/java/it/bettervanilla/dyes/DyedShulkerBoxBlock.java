package it.bettervanilla.dyes;

import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

/**
 * A shulker box in one of the four dyes. Its block entity is a normal shulker box; the client picks the dyed texture
 * through {@code dyes/mixin/ShulkerBoxRendererMixin}. The base class gets white because the dye index is used instead.
 */
public final class DyedShulkerBoxBlock extends ShulkerBoxBlock {
    private final int dye;

    public DyedShulkerBoxBlock(int dye, BlockBehaviour.Properties properties) {
        super(DyeColor.WHITE, properties);
        this.dye = dye;
    }

    /** Index into {@link DyedBlocks#COLORS}. */
    public int dye() {
        return dye;
    }
}
