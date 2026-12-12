package it.bettervanilla.trainingdummy;

import it.bettervanilla.core.BetterVanillaConfig;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;

/** The training dummy item: places a tagged armor stand that records the damage it receives. */
public final class TrainingDummyItem extends Item {
    public TrainingDummyItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        if (!(context.getLevel() instanceof ServerLevel level)) {
            return InteractionResult.SUCCESS;
        }
        if (!BetterVanillaConfig.enabled(TrainingDummyMod.FEATURE)
                || !(context.getPlayer() instanceof ServerPlayer player) || player.isSpectator()) {
            return InteractionResult.FAIL;
        }
        BlockPos pos = context.getClickedPos().relative(context.getClickedFace());
        ArmorStand stand = new ArmorStand(level, pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5);
        stand.snapTo(stand.position(), player.getYRot() + 180.0F, 0.0F);
        stand.setShowArms(true);
        stand.setNoBasePlate(true);
        stand.setCustomName(Component.translatable("item.bettervanilla.training_dummy"));
        stand.addTag(TrainingDummyMod.TAG);
        if (!level.noCollision(stand) || !level.addFreshEntity(stand)) {
            return InteractionResult.FAIL;
        }
        context.getItemInHand().consume(1, player);
        return InteractionResult.SUCCESS;
    }
}
