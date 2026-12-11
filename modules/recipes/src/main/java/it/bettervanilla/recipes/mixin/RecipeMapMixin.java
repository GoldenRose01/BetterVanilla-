package it.bettervanilla.recipes.mixin;

import it.bettervanilla.core.BetterVanillaConfig;
import it.bettervanilla.recipes.RecipesMod;
import java.util.stream.Stream;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeMap;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Hides the two vanilla dye recipes from the recipe map while their switch is on. The recipe files are not
 * replaced, so switching a feature off and reloading gives back the exact vanilla recipe.
 */
@Mixin(RecipeMap.class)
public abstract class RecipeMapMixin {
    @Redirect(
            method = "create",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/core/HolderLookup;listElements()Ljava/util/stream/Stream;")
    )
    private static Stream<Holder.Reference<Recipe<?>>> bettervanilla$hideDisabledDyes(HolderLookup<Recipe<?>> lookup) {
        return lookup.listElements().filter(ref -> !bettervanilla$isHidden(ref.key().identifier().toString()));
    }

    private static boolean bettervanilla$isHidden(String id) {
        if (id.equals("minecraft:cyan_dye_from_pitcher_plant")) {
            return BetterVanillaConfig.enabled(RecipesMod.CYAN_PITCHER);
        }
        if (id.equals("minecraft:orange_dye_from_torchflower")) {
            return BetterVanillaConfig.enabled(RecipesMod.ORANGE_TORCHFLOWER);
        }
        return false;
    }
}
