package it.bettervanilla.dyes.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import it.bettervanilla.dyes.DyedShulkerBoxBlock;
import it.bettervanilla.dyes.client.DyedShulkerSprites;
import it.bettervanilla.dyes.client.ShulkerSpriteAccess;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.ShulkerBoxRenderer;
import net.minecraft.client.renderer.blockentity.state.ShulkerBoxRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Draws dyed shulker boxes with their own sprite. The sprite is stored on the render state when it is extracted, and
 * the sprite lookup in submit uses it instead of the vanilla colour sprite. Vanilla boxes are not affected.
 */
@Mixin(ShulkerBoxRenderer.class)
abstract class ShulkerBoxRendererMixin {
    private static final ThreadLocal<SpriteId> BETTERVANILLA_SPRITE = new ThreadLocal<>();

    @Inject(method = "extractRenderState(Lnet/minecraft/world/level/block/entity/ShulkerBoxBlockEntity;"
            + "Lnet/minecraft/client/renderer/blockentity/state/ShulkerBoxRenderState;FLnet/minecraft/world/phys/Vec3;"
            + "Lnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;)V", at = @At("RETURN"))
    private void bettervanilla$extract(ShulkerBoxBlockEntity blockEntity, ShulkerBoxRenderState state, float partial,
            Vec3 cameraPos, ModelFeatureRenderer.CrumblingOverlay overlay, CallbackInfo ci) {
        BlockState blockState = blockEntity.getBlockState();
        if (blockState.getBlock() instanceof DyedShulkerBoxBlock dyed) {
            ((ShulkerSpriteAccess) state).bettervanilla$setSprite(DyedShulkerSprites.sprite(dyed.dye()));
        }
    }

    @Inject(method = "submit(Lnet/minecraft/client/renderer/blockentity/state/ShulkerBoxRenderState;"
            + "Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;"
            + "Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V", at = @At("HEAD"))
    private void bettervanilla$pushSprite(ShulkerBoxRenderState state, PoseStack poseStack,
            SubmitNodeCollector collector, CameraRenderState camera, CallbackInfo ci) {
        BETTERVANILLA_SPRITE.set(((ShulkerSpriteAccess) state).bettervanilla$sprite());
    }

    @Inject(method = "submit(Lnet/minecraft/client/renderer/blockentity/state/ShulkerBoxRenderState;"
            + "Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;"
            + "Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V", at = @At("RETURN"))
    private void bettervanilla$popSprite(ShulkerBoxRenderState state, PoseStack poseStack,
            SubmitNodeCollector collector, CameraRenderState camera, CallbackInfo ci) {
        BETTERVANILLA_SPRITE.remove();
    }

    @Redirect(method = "submit(Lnet/minecraft/client/renderer/blockentity/state/ShulkerBoxRenderState;"
            + "Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;"
            + "Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/Sheets;"
                    + "getShulkerBoxSprite(Lnet/minecraft/world/item/DyeColor;)"
                    + "Lnet/minecraft/client/resources/model/sprite/SpriteId;"))
    private SpriteId bettervanilla$colourSprite(DyeColor color) {
        SpriteId dyed = BETTERVANILLA_SPRITE.get();
        return dyed != null ? dyed : Sheets.getShulkerBoxSprite(color);
    }
}
