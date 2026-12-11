package it.bettervanilla.beacon;

import com.google.gson.JsonObject;
import it.bettervanilla.core.BetterVanillaConfig;
import net.fabricmc.api.ModInitializer;

public final class BeaconMod implements ModInitializer {
    @Override
    public void onInitialize() {
        JsonObject defaults = new JsonObject();
        defaults.addProperty("beaconEnabled", true);
        defaults.addProperty("beaconRequiredLevel", 4);
        defaults.addProperty("beaconCooldownTicks", 20);
        defaults.addProperty("beaconRange", 50);
        defaults.addProperty("saturationAmplifier", 4);
        BetterVanillaConfig.register(defaults);
    }
}
