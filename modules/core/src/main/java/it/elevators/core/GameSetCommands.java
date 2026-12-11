package it.elevators.core;
import com.mojang.brigadier.CommandDispatcher;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.server.permissions.Permissions;
public final class GameSetCommands {
    private GameSetCommands() {}
    public static void register() { CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> register(dispatcher)); }
    private static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        var root = Commands.literal("gameset").requires(source -> source.permissions().hasPermission(Permissions.COMMANDS_GAMEMASTER));
        GameSetFeatureRegistry.attachTo(root);
        dispatcher.register(root);
    }
}
