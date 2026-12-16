package it.bettervanilla.beacon;

import com.google.gson.JsonObject;
import it.bettervanilla.core.BetterVanillaConfig;
import net.fabricmc.api.ModInitializer;

public final class BeaconMod implements ModInitializer {
    @Override
    public void onInitialize() {
        // Beacon settings are gamerules now (see GameplayRules); no config defaults remain here.
        BetterVanillaConfig.register(new JsonObject());
    }
}
