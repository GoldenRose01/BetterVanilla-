package it.bettervanilla.dyes;

import it.bettervanilla.core.BetterVanillaConfig;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

/**
 * A brush dyed with one of the four dyes. Right clicking a dyed block paints it in place; a dispenser facing a
 * dyed block paints it too.
 */
public final class DyedBrushItem extends Item {
    private final int color;

    public DyedBrushItem(int color, Item.Properties properties) {
        super(properties);
        this.color = color;
    }

    public int color() {
        return color;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        if (!BetterVanillaConfig.enabled(DyesMod.FEATURE)) {
            return InteractionResult.PASS;
        }
        if (level.isClientSide()) {
            return InteractionResult.SUCCESS;
        }
        BlockPos pos = context.getClickedPos();
        BlockState state = level.getBlockState(pos);
        return DyedBlocks.paint(level, pos, state, color) ? InteractionResult.SUCCESS : InteractionResult.PASS;
    }
}
