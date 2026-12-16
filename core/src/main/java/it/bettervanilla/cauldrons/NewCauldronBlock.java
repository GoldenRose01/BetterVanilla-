package it.bettervanilla.cauldrons;

import it.bettervanilla.core.BetterVanillaConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * A cauldron filled with one substance (ice, honey, slime or magma). Right clicking it with an empty hand
 * gives the substance back and turns it into an empty vanilla cauldron.
 */
public final class NewCauldronBlock extends Block {
    private static final VoxelShape SHAPE = Shapes.join(
            Block.box(0, 0, 0, 16, 16, 16), Block.box(2, 4, 2, 14, 16, 14), BooleanOp.ONLY_FIRST);

    private final Item fillItem;
    private final String feature;

    public NewCauldronBlock(String feature, Item fillItem, BlockBehaviour.Properties properties) {
        super(properties);
        this.feature = feature;
        this.fillItem = fillItem;
    }

    public Item fillItem() {
        return fillItem;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
            BlockHitResult hitResult) {
        if (!BetterVanillaConfig.enabled(feature)) {
            return InteractionResult.PASS;
        }
        if (level.isClientSide()) {
            return InteractionResult.SUCCESS;
        }
        ItemStack returned = new ItemStack(fillItem);
        if (!player.getInventory().add(returned)) {
            Block.popResource(level, pos, returned);
        }
        level.setBlock(pos, Blocks.CAULDRON.defaultBlockState(), Block.UPDATE_ALL);
        return InteractionResult.SUCCESS;
    }
}
