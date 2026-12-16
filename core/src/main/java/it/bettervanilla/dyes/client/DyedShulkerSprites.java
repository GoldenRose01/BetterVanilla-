package it.bettervanilla.dyes.client;

import it.bettervanilla.dyes.DyedBlocks;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.resources.Identifier;

/** Sprites for the dyed shulker boxes. The textures live in assets/bettervanilla/textures/entity/shulker/. */
public final class DyedShulkerSprites {
    private static final SpriteId[] SPRITES = new SpriteId[DyedBlocks.COLORS.length];

    private DyedShulkerSprites() {}

    public static SpriteId sprite(int dye) {
        if (SPRITES[dye] == null) {
            Identifier name = Identifier.fromNamespaceAndPath("bettervanilla", "shulker_" + DyedBlocks.COLORS[dye]);
            SPRITES[dye] = Sheets.SHULKER_MAPPER.apply(name);
        }
        return SPRITES[dye];
    }
}
