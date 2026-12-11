package it.elevators.mixin;
import it.elevators.BeaconAppleHandler;
import net.minecraft.world.entity.item.ItemEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(ItemEntity.class)
abstract class BeaconItemEntityMixin {
    @Inject(method = "tick", at = @At("HEAD"))
    private void bettervanilla$activateBeaconBonus(CallbackInfo ci) { BeaconAppleHandler.tryActivate((ItemEntity)(Object)this); }
}
