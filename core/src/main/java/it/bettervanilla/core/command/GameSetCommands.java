package it.bettervanilla.core.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import it.bettervanilla.core.BetterVanillaConfig;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.server.permissions.PermissionCheck;
import net.minecraft.server.permissions.Permissions;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;

/**
 * The single {@code /gameset} root. Sub-mods attach their branch from their own initializer with {@link #addBranch};
 * the root is built once per command dispatcher and contains only the branches of installed modules.
 */
public final class GameSetCommands {
    private static final Map<String, Supplier<LiteralArgumentBuilder<CommandSourceStack>>> BRANCHES = new LinkedHashMap<>();

    private GameSetCommands() {}

    /**
     * Registers a top-level branch such as {@code player} or {@code treecut}. A second module that tries to add the
     * same literal is ignored and logged, so the first one keeps working.
     */
    public static synchronized void addBranch(String literal, Supplier<LiteralArgumentBuilder<CommandSourceStack>> branch) {
        if (BRANCHES.containsKey(literal)) {
            BetterVanillaConfig.LOGGER.warn("/gameset {} is already provided by another module; ignoring the duplicate", literal);
            return;
        }
        BRANCHES.put(literal, branch);
    }

    /** Called once by the core initializer. */
    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> register(dispatcher));
    }

    private static synchronized void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        LiteralArgumentBuilder<CommandSourceStack> root = Commands.literal("gameset")
                .requires(Commands.hasPermission(new PermissionCheck.Require(Permissions.COMMANDS_GAMEMASTER)));
        for (Supplier<LiteralArgumentBuilder<CommandSourceStack>> branch : BRANCHES.values()) {
            root.then(branch.get());
        }
        dispatcher.register(root);
    }
}
