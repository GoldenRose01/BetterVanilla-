package it.bettervanilla.recipes;

import com.google.gson.JsonObject;
import it.bettervanilla.core.BetterVanillaConfig;
import it.bettervanilla.core.command.FeatureCommands;
import it.bettervanilla.core.command.GameSetCommands;
import net.fabricmc.api.ModInitializer;

/**
 * Vanilla dye recipes that conflict with the extra dyes (17B, 17C).
 * Pitcher plant also makes cyan dye, and torchflower also makes orange dye: with the extra dyes on, both
 * recipes would match the same item and the game would pick one at random. The switches replace the vanilla
 * recipes with placeholders (as Nekoma's Fixed does). Off restores the vanilla recipes.
 */
public final class RecipesMod implements ModInitializer {
    public static final String CYAN_PITCHER = "disable_cyan_pitcher_dye";
    public static final String ORANGE_TORCHFLOWER = "disable_orange_torchflower_dye";

    @Override
    public void onInitialize() {
        JsonObject defaults = new JsonObject();
        defaults.addProperty(CYAN_PITCHER, false);
        defaults.addProperty(ORANGE_TORCHFLOWER, false);
        BetterVanillaConfig.register(defaults);
        GameSetCommands.addBranch(CYAN_PITCHER, () -> FeatureCommands.toggle(CYAN_PITCHER));
        GameSetCommands.addBranch(ORANGE_TORCHFLOWER, () -> FeatureCommands.toggle(ORANGE_TORCHFLOWER));
    }
}
