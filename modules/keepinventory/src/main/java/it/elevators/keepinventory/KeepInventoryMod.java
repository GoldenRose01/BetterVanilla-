package it.elevators.keepinventory;
import it.elevators.command.KeepInventoryAccess;
import it.elevators.core.GameSetFeatureRegistry;
import net.fabricmc.api.ModInitializer;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
public final class KeepInventoryMod implements ModInitializer {
    @Override public void onInitialize() {
        GameSetFeatureRegistry.register(root -> root.then(Commands.literal("player")
            .then(Commands.literal("keepinventory")
                .then(toggle("on", true)).then(toggle("off", false)))));
    }
    private static com.mojang.brigadier.builder.LiteralArgumentBuilder<net.minecraft.commands.CommandSourceStack> toggle(String id, boolean enabled) {
        return Commands.literal(id).then(Commands.argument("player", EntityArgument.player()).executes(c -> {
            var target = EntityArgument.getPlayer(c, "player");
            ((KeepInventoryAccess) target).betterVanilla$setKeepInventoryEnabled(enabled);
            target.sendSystemMessage(Component.literal("KeepInventory personale " + (enabled ? "attivato" : "disattivato") + "."));
            c.getSource().sendSuccess(() -> Component.literal("KeepInventory " + (enabled ? "attivato" : "disattivato") + " per " + target.getGameProfile().name() + "."), true);
            return 1;
        }));
    }
}
