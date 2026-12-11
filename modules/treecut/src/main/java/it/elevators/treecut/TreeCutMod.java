package it.elevators.treecut;
import it.elevators.core.GameSetFeatureRegistry;
import it.elevators.tree.TreeCutMode;
import it.elevators.tree.TreeFeller;
import net.fabricmc.api.ModInitializer;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
public final class TreeCutMod implements ModInitializer {
    @Override public void onInitialize() {
        TreeFeller.register();
        GameSetFeatureRegistry.register(root -> root.then(Commands.literal("treecut")
            .then(Commands.literal("off").executes(c -> set(c.getSource(), TreeCutMode.OFF)))
            .then(Commands.literal("fell").executes(c -> set(c.getSource(), TreeCutMode.FELL)))
            .then(Commands.literal("chop").executes(c -> set(c.getSource(), TreeCutMode.CHOP)))));
    }
    private static int set(net.minecraft.commands.CommandSourceStack source, TreeCutMode mode) {
        it.elevators.BetterVanillaConfig.setString("treecut", mode.getId());
        source.sendSuccess(() -> Component.literal("TreeCut mode impostato su: " + mode.getId() + "."), true);
        return 1;
    }
}
