package it.bettervanilla.easyanvils;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AnvilBlock;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.SimpleMenuProvider;

/**
 * An anvil that also holds {@value StoredAnvilBlockEntity#SLOTS}-slot storage. A normal click opens the anvil
 * screen; a sneaking click opens the storage.
 */
public final class StoredAnvilBlock extends AnvilBlock implements EntityBlock {
    public StoredAnvilBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new StoredAnvilBlockEntity(pos, state);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos,
                                               Player player, BlockHitResult hit) {
        return interact(state, level, pos, player);
    }

    /** Shared with the vanilla-anvil conversion: sneaking opens the storage, otherwise the anvil screen. */
    public static InteractionResult interact(BlockState state, Level level, BlockPos pos, Player player) {
        if (level.isClientSide()) return InteractionResult.SUCCESS;
        if (!(player instanceof ServerPlayer serverPlayer)) return InteractionResult.PASS;
        if (player.isShiftKeyDown() && level.getBlockEntity(pos) instanceof StoredAnvilBlockEntity storage) {
            serverPlayer.openMenu(new SimpleMenuProvider(
                    (id, inventory, opener) -> ChestMenu.threeRows(id, inventory, storage.storage()),
                    state.getBlock().getName()));
        } else {
            serverPlayer.openMenu(state.getMenuProvider(level, pos));
        }
        return InteractionResult.SUCCESS;
    }
}
