package it.bettervanilla.dyes.client;

import net.minecraft.client.resources.model.sprite.SpriteId;

/** Implemented by the shulker render state mixin so a dyed shulker can carry its own sprite. */
public interface ShulkerSpriteAccess {
    SpriteId bettervanilla$sprite();

    void bettervanilla$setSprite(SpriteId sprite);
}
