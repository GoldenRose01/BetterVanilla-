package it.bettervanilla.dyes;

import it.bettervanilla.core.BetterVanillaConfig;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.dispenser.DispenseBehavior.DispenseResult;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.state.BlockState;
import com.mojang.serialization.MapCodec;

/**
 * A brush dyed with one of the four dyes. Right clicking a dyed block paints it in place; a dispenser facing a
 * dyed block paints it too. Durability is 64 uses, the same as the vanilla brush, and each successful paint costs
 * one use, whether it was made by a player or a dispenser.
 */
public final class DyedBrushItem extends Item {
    public static final int DURABILITY = 64;

    private final int color;

    public DyedBrushItem(int color, Item.Properties properties) {
        super(properties);
        this.color = color;
    }

    /** Item properties for a dyed brush: 64 durability and a dispenser behaviour that paints the faced block. */
    public static Item.Properties properties(int color, Item.Properties base) {
        return base.durability(DURABILITY)
                .component(DataComponents.DISPENSE_BEHAVIOR, Holder.direct(List.of(new PaintBehavior(color))));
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
        if (!DyedBlocks.paint(level, pos, state, color)) {
            return InteractionResult.PASS;
        }
        Player player = context.getPlayer();
        if (player != null) {
            context.getItemInHand().hurtAndBreak(1, player, context.getHand());
        }
        return InteractionResult.SUCCESS;
    }

    /** Dispenser behaviour: paints the block in front of the dispenser, or drops nothing and fails. */
    private static final class PaintBehavior implements DispenseBehavior {
        private final int color;

        PaintBehavior(int color) {
            this.color = color;
        }

        @Override
        public DispenseResult execute(BlockSource source, ItemStack stack) {
            if (!BetterVanillaConfig.enabled(DyesMod.FEATURE)) {
                return DispenseResult.failure();
            }
            Direction facing = source.state().getValue(DispenserBlock.FACING);
            BlockPos target = source.pos().relative(facing);
            BlockState state = source.level().getBlockState(target);
            if (!DyedBlocks.paint(source.level(), target, state, color)) {
                return DispenseResult.failure();
            }
            ItemStack used = stack;
            used.hurtAndBreak(1, source.level(), null, broken -> { });
            return DispenseResult.success(used);
        }

        @Override
        public MapCodec<? extends DispenseBehavior> codec() {
            return MapCodec.unit(new PaintBehavior(color));
        }
    }
}
