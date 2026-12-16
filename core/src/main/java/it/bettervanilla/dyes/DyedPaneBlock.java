package it.bettervanilla.dyes;

import net.minecraft.world.level.block.IronBarsBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

/** A stained glass pane for one of the dyes. Same shape and behaviour as the vanilla pane; only the texture differs. */
public final class DyedPaneBlock extends IronBarsBlock {
    public DyedPaneBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }
}
