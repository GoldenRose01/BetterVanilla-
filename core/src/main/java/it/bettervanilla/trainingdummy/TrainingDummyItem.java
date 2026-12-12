package it.bettervanilla.trainingdummy;

import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.Vec3;

/** The training dummy item: places a {@link TrainingDummyEntity} on the clicked face. */
public final class TrainingDummyItem extends Item {
    public TrainingDummyItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        if (!(context.getLevel() instanceof ServerLevel level)) {
            return InteractionResult.SUCCESS;
        }
        Player player = context.getPlayer();
        if (!TrainingDummyMod.enabled() || player == null || player.isSpectator()
                || context.getClickedFace() == Direction.DOWN) {
            return InteractionResult.FAIL;
        }
        BlockPlaceContext placeContext = new BlockPlaceContext(context);
        if (!placeContext.canPlace()) {
            return InteractionResult.FAIL;
        }
        Vec3 at = Vec3.atBottomCenterOf(placeContext.getClickedPos());
        TrainingDummyEntity dummy = new TrainingDummyEntity(TrainingDummyMod.entityType(), level);
        dummy.snapTo(at.x, at.y, at.z, Mth.wrapDegrees(context.getRotation()) + 180.0F, 0.0F);
        if (!level.noCollision(dummy, dummy.getBoundingBox())
                || !level.getEntities(dummy, dummy.getBoundingBox()).isEmpty()) {
            return InteractionResult.FAIL;
        }
        level.addFreshEntity(dummy);
        level.playSound(null, at.x, at.y, at.z, SoundEvents.ARMOR_STAND_PLACE, SoundSource.BLOCKS, 0.75F, 0.8F);
        dummy.gameEvent(GameEvent.ENTITY_PLACE, player);
        context.getItemInHand().consume(1, player);
        return InteractionResult.SUCCESS;
    }
}
