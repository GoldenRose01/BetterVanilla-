package it.bettervanilla.cauldrons.mixin;

import it.bettervanilla.cauldrons.CauldronInteractionHandler;
import net.minecraft.world.entity.item.ItemEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemEntity.class)
abstract class ItemEntityCauldronMixin {
    @Inject(method = "tick", at = @At("HEAD"))
    private void bettervanilla$convertInCauldron(CallbackInfo ci) {
        CauldronInteractionHandler.tryConvert((ItemEntity) (Object) this);
    }
}
