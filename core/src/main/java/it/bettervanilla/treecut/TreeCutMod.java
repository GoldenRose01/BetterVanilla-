package it.bettervanilla.treecut;

import com.google.gson.JsonObject;
import it.bettervanilla.core.BetterVanillaConfig;
import it.bettervanilla.core.command.GameSetCommands;
import net.fabricmc.api.ModInitializer;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

/** Sneak-chop tree cutting: mode {@code off}, {@code fell} or {@code chop}, changed with {@code /gameset treecut}. */
public final class TreeCutMod implements ModInitializer {
    @Override
    public void onInitialize() {
        JsonObject defaults = new JsonObject();
        defaults.addProperty(TreeCutSettings.KEY, TreeCutMode.FELL.getId());
        defaults.addProperty("treeMaxLogs", 256);
        defaults.addProperty("treeMaxLeaves", 512);
        BetterVanillaConfig.register(defaults);

        TreeFeller.register();
        GameSetCommands.addBranch("treecut", () -> Commands.literal("treecut")
                .then(Commands.literal("off").executes(c -> set(c.getSource(), TreeCutMode.OFF)))
                .then(Commands.literal("fell").executes(c -> set(c.getSource(), TreeCutMode.FELL)))
                .then(Commands.literal("chop").executes(c -> set(c.getSource(), TreeCutMode.CHOP))));
    }

    private static int set(CommandSourceStack source, TreeCutMode mode) {
        TreeCutSettings.setMode(mode);
        source.sendSuccess(() -> Component.literal("TreeCut mode impostato su: " + mode.getId() + "."), true);
        return 1;
    }
}
