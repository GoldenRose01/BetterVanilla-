package it.bettervanilla.dyes.mixin;

import it.bettervanilla.dyes.client.ShulkerSpriteAccess;
import net.minecraft.client.renderer.blockentity.state.ShulkerBoxRenderState;
import net.minecraft.client.resources.model.sprite.SpriteId;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(ShulkerBoxRenderState.class)
abstract class ShulkerBoxRenderStateMixin implements ShulkerSpriteAccess {
    @Unique
    private SpriteId bettervanilla$sprite;

    @Unique
    @Override
    public SpriteId bettervanilla$sprite() {
        return bettervanilla$sprite;
    }

    @Unique
    @Override
    public void bettervanilla$setSprite(SpriteId sprite) {
        this.bettervanilla$sprite = sprite;
    }
}
