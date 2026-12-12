package it.bettervanilla.trainingdummy.client.mixin;

import it.bettervanilla.trainingdummy.TrainingDummyMod;
import it.bettervanilla.trainingdummy.client.TrainingDummyRenderer;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.world.entity.EntityType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.HashMap;
import java.util.Map;

/**
 * Adds the training dummy renderer to the entity renderer map. Fabric 26.4 has no public entity renderer registry,
 * so the map that vanilla builds is extended here.
 */
@Mixin(EntityRenderers.class)
abstract class TrainingDummyEntityRenderersMixin {
    @Inject(method = "createEntityRenderers", at = @At("RETURN"), cancellable = true)
    private static void bettervanilla$addTrainingDummy(EntityRendererProvider.Context context,
            CallbackInfoReturnable<Map<EntityType<?>, EntityRenderer<?, ?>>> callback) {
        Map<EntityType<?>, EntityRenderer<?, ?>> renderers = new HashMap<>(callback.getReturnValue());
        renderers.put(TrainingDummyMod.entityType(), new TrainingDummyRenderer(context));
        callback.setReturnValue(renderers);
    }
}
