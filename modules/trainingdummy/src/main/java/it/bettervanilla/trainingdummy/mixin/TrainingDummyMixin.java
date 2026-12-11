package it.bettervanilla.trainingdummy.mixin;

import it.bettervanilla.trainingdummy.TrainingDummyMod;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.decoration.ArmorStand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ArmorStand.class)
abstract class TrainingDummyMixin {
    @Inject(method = "hurtServer", at = @At("HEAD"), cancellable = true)
    private void bettervanilla$recordHit(ServerLevel level, DamageSource source, float amount,
                                         CallbackInfoReturnable<Boolean> callback) {
        if (TrainingDummyMod.isDummy((ArmorStand) (Object) this)) {
            if (source.getEntity() instanceof ServerPlayer player) {
                TrainingDummyMod.showDamage(player, amount);
            }
            callback.setReturnValue(false);
        }
    }
}
