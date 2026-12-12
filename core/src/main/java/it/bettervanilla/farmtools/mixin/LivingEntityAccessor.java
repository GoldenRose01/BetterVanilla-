package it.bettervanilla.farmtools.mixin;

import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

/** Reads and writes the attack strength ticker used by the sickle's secondary-hand attack. */
@Mixin(LivingEntity.class)
public interface LivingEntityAccessor {
    @Accessor("attackStrengthTicker")
    int bettervanilla$getAttackStrengthTicker();

    @Accessor("attackStrengthTicker")
    void bettervanilla$setAttackStrengthTicker(int value);

    /** Private in LivingEntity; refreshes equipment-driven attribute modifiers after a hand swap. */
    @Invoker("detectEquipmentUpdates")
    void bettervanilla$detectEquipmentUpdates();
}
