package it.bettervanilla.sniffer;

import com.google.gson.JsonObject;
import it.bettervanilla.core.BetterVanillaConfig;
import it.bettervanilla.core.command.FeatureCommands;
import it.bettervanilla.core.command.GameSetCommands;
import net.fabricmc.api.ModInitializer;

/** Sniffer digging loot per biome (approved code 14C and 14D). */
public final class SnifferMod implements ModInitializer {
    public static final String FEATURE = "sniffer_loot";

    @Override
    public void onInitialize() {
        JsonObject defaults = new JsonObject();
        defaults.addProperty(FEATURE, false);
        BetterVanillaConfig.register(defaults);
        GameSetCommands.addBranch(FEATURE, () -> FeatureCommands.toggle(FEATURE));
    }
}
