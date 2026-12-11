package it.bettervanilla.core.command;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import it.bettervanilla.core.BetterVanillaConfig;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

/** Shared {@code /gameset <feature> [on|off]} branch for optional features that are toggled by one config key. */
public final class FeatureCommands {
    private FeatureCommands() {}

    public static LiteralArgumentBuilder<CommandSourceStack> toggle(String feature) {
        return Commands.literal(feature)
                .executes(context -> report(context.getSource(), feature, false))
                .then(Commands.literal("on").executes(context -> set(context.getSource(), feature, true)))
                .then(Commands.literal("off").executes(context -> set(context.getSource(), feature, false)));
    }

    private static int set(CommandSourceStack source, String feature, boolean enabled) {
        BetterVanillaConfig.setBoolean(feature, enabled);
        return report(source, feature, true);
    }

    private static int report(CommandSourceStack source, String feature, boolean changed) {
        boolean enabled = BetterVanillaConfig.enabled(feature);
        source.sendSuccess(() -> Component.literal(feature + " = " + (enabled ? "on" : "off")
                + (changed ? ". Usa /reload per aggiornare le ricette." : "")), changed);
        return 1;
    }
}
