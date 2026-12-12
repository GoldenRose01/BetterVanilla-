package it.bettervanilla.easyanvils;

import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Containers;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

/** Holds the storage of a {@link StoredAnvilBlock}. The items are dropped when the anvil is removed. */
public final class StoredAnvilBlockEntity extends BlockEntity {
    private final SimpleContainer storage = new SimpleContainer(EasyAnvilsMod.STORAGE_SLOTS) {
        @Override
        public void setChanged() {
            super.setChanged();
            StoredAnvilBlockEntity.this.setChanged();
        }
    };

    public StoredAnvilBlockEntity(BlockPos pos, BlockState state) {
        super(EasyAnvilsMod.STORED_ANVIL_ENTITY, pos, state);
    }

    public Container storage() {
        return storage;
    }

    /** Copies the current items, for moving them to a replacement anvil. */
    public NonNullList<ItemStack> snapshot() {
        NonNullList<ItemStack> items = NonNullList.withSize(EasyAnvilsMod.STORAGE_SLOTS, ItemStack.EMPTY);
        for (int i = 0; i < EasyAnvilsMod.STORAGE_SLOTS; i++) {
            items.set(i, storage.getItem(i).copy());
        }
        return items;
    }

    /** Empties the storage without dropping anything. Used after {@link #snapshot()} when the block is replaced. */
    public void clearStorage() {
        storage.clearContent();
    }

    /** Puts items from {@link #snapshot()} back into the storage. */
    public void restore(NonNullList<ItemStack> items) {
        for (int i = 0; i < EasyAnvilsMod.STORAGE_SLOTS && i < items.size(); i++) {
            storage.setItem(i, items.get(i));
        }
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        ContainerHelper.saveAllItems(output, snapshot());
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        NonNullList<ItemStack> items = NonNullList.withSize(EasyAnvilsMod.STORAGE_SLOTS, ItemStack.EMPTY);
        ContainerHelper.loadAllItems(input, items);
        restore(items);
    }

    @Override
    public void preRemoveSideEffects(BlockPos pos, BlockState state) {
        Level level = getLevel();
        if (level != null && !level.isClientSide()) {
            Containers.dropContents(level, pos, storage);
        }
        super.preRemoveSideEffects(pos, state);
    }
}
