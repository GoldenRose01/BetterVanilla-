package it.bettervanilla.core;

import it.bettervanilla.core.command.GameSetCommands;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * BetterVanilla+ core. Starts on its own with no gameplay features: it loads the shared config and registers the
 * {@code /gameset} root that the sub-mods extend.
 */
public final class BetterVanillaCore implements ModInitializer {
    public static final String MOD_ID = "bettervanilla";
    public static final Logger LOGGER = LoggerFactory.getLogger("BetterVanilla+");

    @Override
    public void onInitialize() {
        BetterVanillaConfig.load();
        FeatureConditions.register();
        GameplayRules.register();
        BetterVanillaTab.register();
        GameSetCommands.register();
        LOGGER.info("BetterVanilla+ core initialized");
    }
}
