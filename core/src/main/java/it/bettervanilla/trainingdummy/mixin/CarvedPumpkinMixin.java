package it.bettervanilla.trainingdummy.mixin;

import it.bettervanilla.trainingdummy.TrainingDummyMod;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.CarvedPumpkinBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** A carved pumpkin placed on a hay bale summons the training dummy instead of a golem. */
@Mixin(CarvedPumpkinBlock.class)
abstract class CarvedPumpkinMixin {
    @Inject(method = "trySpawnGolem", at = @At("HEAD"), cancellable = true)
    private void bettervanilla$summonTrainingDummy(Level level, BlockPos pos, CallbackInfo callback) {
        if (TrainingDummyMod.trySummon(level, pos)) {
            callback.cancel();
        }
    }
}
