package it.bettervanilla.villagertrade;

import it.bettervanilla.core.command.GameSetCommands;
import net.fabricmc.api.ModInitializer;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.phys.AABB;

import java.util.Comparator;

/** Villager trade editor: {@code /gameset villagertrade}. */
public final class VillagerTradeMod implements ModInitializer {
    @Override
    public void onInitialize() {
        GameSetCommands.addBranch("villagertrade", () -> Commands.literal("villagertrade")
                .executes(context -> open(context.getSource())));
    }

    private static int open(CommandSourceStack source) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        ServerPlayer player = source.getPlayerOrException();
        AABB searchArea = player.getBoundingBox().inflate(16.0, 8.0, 16.0);
        Villager nearest = player.level().getEntitiesOfClass(Villager.class, searchArea).stream()
                .min(Comparator.comparingDouble(player::distanceToSqr))
                .orElse(null);
        if (nearest == null) {
            source.sendFailure(Component.literal("Non trovo villager entro 16 blocchi."));
            return 0;
        }
        VillagerTradeMenu.open(player, nearest);
        return 1;
    }
}
