package it.elevators.core;
import it.elevators.BetterVanillaConfig;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
public final class BetterVanillaCore implements ModInitializer {
    public static final String MOD_ID = "bettervanilla";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    @Override public void onInitialize() { BetterVanillaConfig.load(); GameSetCommands.register(); LOGGER.info("BetterVanilla+ core initialized"); }
}
