package it.elevators.villagertrades;
import it.elevators.command.VillagerTradeMenu;
import it.elevators.core.GameSetFeatureRegistry;
import net.fabricmc.api.ModInitializer;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.phys.AABB;
import java.util.Comparator;
public final class VillagerTradesMod implements ModInitializer {
    @Override public void onInitialize() {
        GameSetFeatureRegistry.register(root -> root.then(Commands.literal("villagertrade")
            .executes(c -> open(c.getSource()))));
    }
    private static int open(net.minecraft.commands.CommandSourceStack source) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        ServerPlayer player = source.getPlayerOrException();
        AABB area = player.getBoundingBox().inflate(16.0, 8.0, 16.0);
        Villager nearest = player.level().getEntitiesOfClass(Villager.class, area).stream()
            .min(Comparator.comparingDouble(player::distanceToSqr)).orElse(null);
        if (nearest == null) { source.sendFailure(Component.literal("Non trovo villager entro 16 blocchi.")); return 0; }
        VillagerTradeMenu.open(player, nearest); return 1;
    }
}
