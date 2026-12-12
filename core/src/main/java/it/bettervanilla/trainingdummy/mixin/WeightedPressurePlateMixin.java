package it.bettervanilla.trainingdummy.mixin;

import it.bettervanilla.trainingdummy.TrainingDummyEntity;
import it.bettervanilla.trainingdummy.TrainingDummyMod;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.WeightedPressurePlateBlock;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Standing a dummy on a weighted pressure plate outputs its last damage as a redstone signal (max 15). */
@Mixin(WeightedPressurePlateBlock.class)
abstract class WeightedPressurePlateMixin {
    @Inject(method = "getSignalStrength", at = @At("HEAD"), cancellable = true)
    private void bettervanilla$dummyOutput(Level level, BlockPos pos, CallbackInfoReturnable<Integer> callback) {
        if (!TrainingDummyMod.enabled()) {
            return;
        }
        // The plate's pressed box: 14/16 wide, 4/16 tall (same as Block.column(14, 0, 4)).
        AABB box = new AABB(pos.getX() + 1.0 / 16.0, pos.getY(), pos.getZ() + 1.0 / 16.0,
                pos.getX() + 15.0 / 16.0, pos.getY() + 4.0 / 16.0, pos.getZ() + 15.0 / 16.0);
        var dummies = level.getEntitiesOfClass(TrainingDummyEntity.class, box, EntitySelector.ENTITY_STILL_ALIVE);
        if (!dummies.isEmpty()) {
            callback.setReturnValue(Math.min(dummies.getFirst().getLastDamage(), 15));
        }
    }
}
