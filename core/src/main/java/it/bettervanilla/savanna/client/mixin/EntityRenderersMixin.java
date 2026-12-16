package it.bettervanilla.savanna.client.mixin;

import it.bettervanilla.savanna.Termite;
import it.bettervanilla.savanna.client.TermiteRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Adds the termite renderer to vanilla's renderer list. Fabric 30.0.3 has no public entity renderer registry, so
 * this runs at the end of {@link EntityRenderers#bootstrap} and registers under the entity's own id.
 */
@Mixin(EntityRenderers.class)
abstract class EntityRenderersMixin {
    private static final Logger LOGGER = LoggerFactory.getLogger("bettervanilla/termite");

    @Inject(method = "bootstrap", at = @At("TAIL"))
    private static void bettervanilla$registerTermite(WritableRegistry<EntityRendererProvider<?>> registry,
            CallbackInfo callback) {
        Identifier id = Identifier.fromNamespaceAndPath("bettervanilla", Termite.PATH);
        Registry.register(registry, id,
                (EntityRendererProvider<Termite>) context -> new TermiteRenderer(context));
        LOGGER.info("Registered termite entity renderer {}", id);
    }
}
