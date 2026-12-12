package it.bettervanilla.cauldrons;

import com.google.gson.JsonObject;
import it.bettervanilla.core.BetterVanillaConfig;
import net.fabricmc.api.ModInitializer;

public final class CauldronMod implements ModInitializer {
    @Override
    public void onInitialize() {
        JsonObject defaults = new JsonObject();
        defaults.addProperty("cauldronEnabled", true);
        BetterVanillaConfig.register(defaults);
    }
}
