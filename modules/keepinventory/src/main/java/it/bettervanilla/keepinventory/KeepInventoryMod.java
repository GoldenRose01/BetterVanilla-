package it.bettervanilla.keepinventory;

import it.bettervanilla.core.command.GameSetCommands;
import net.fabricmc.api.ModInitializer;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

/** Personal keep-inventory: {@code /gameset player keepinventory on|off <player>}. */
public final class KeepInventoryMod implements ModInitializer {
    @Override
    public void onInitialize() {
        GameSetCommands.addBranch("player", () -> Commands.literal("player")
                .then(Commands.literal("keepinventory")
                        .then(setBranch("on", true))
                        .then(setBranch("off", false))));
    }

    private static com.mojang.brigadier.builder.LiteralArgumentBuilder<net.minecraft.commands.CommandSourceStack>
    setBranch(String toggle, boolean enabled) {
        return Commands.literal(toggle)
                .then(Commands.argument("player", EntityArgument.player())
                        .executes(context -> {
                            ServerPlayer target = EntityArgument.getPlayer(context, "player");
                            ((KeepInventoryAccess) target).betterVanilla$setKeepInventoryEnabled(enabled);
                            target.sendSystemMessage(Component.literal("KeepInventory personale "
                                    + (enabled ? "attivato" : "disattivato") + "."));
                            context.getSource().sendSuccess(() -> Component.literal("KeepInventory "
                                    + (enabled ? "attivato" : "disattivato") + " per "
                                    + target.getGameProfile().name() + "."), true);
                            return 1;
                        }));
    }
}
