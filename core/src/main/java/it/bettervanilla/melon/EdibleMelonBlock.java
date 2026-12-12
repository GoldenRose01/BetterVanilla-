package it.bettervanilla.melon;

import it.bettervanilla.core.BetterVanillaConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * A melon block made of eight corner cubes. Right clicking it eats the corner nearest to the point the player
 * clicked, like cake. Removing corners can leave vertical or horizontal halves, since each corner is independent.
 * The glistering variant also heals the player for each corner eaten.
 */
public final class EdibleMelonBlock extends Block {
    /** Corner index bit layout: bit 0 = x (east), bit 1 = y (up), bit 2 = z (south). */
    public static final BooleanProperty[] CORNERS = new BooleanProperty[8];
    private static final VoxelShape[] CORNER_SHAPES = new VoxelShape[8];
    private static final VoxelShape[] SHAPES = new VoxelShape[256];

    static {
        for (int i = 0; i < 8; i++) {
            CORNERS[i] = BooleanProperty.create("corner_" + i);
            int x = (i & 1) * 8;
            int y = ((i >> 1) & 1) * 8;
            int z = ((i >> 2) & 1) * 8;
            CORNER_SHAPES[i] = Block.box(x, y, z, x + 8, y + 8, z + 8);
        }
        for (int mask = 0; mask < 256; mask++) {
            VoxelShape shape = Shapes.empty();
            for (int i = 0; i < 8; i++) {
                if ((mask & (1 << i)) != 0) {
                    shape = Shapes.or(shape, CORNER_SHAPES[i]);
                }
            }
            SHAPES[mask] = shape;
        }
    }

    private static final int NUTRITION_PER_CORNER = 2;
    private static final float SATURATION_PER_CORNER = 0.3F;

    private final boolean glistering;
    private final String feature;

    public EdibleMelonBlock(boolean glistering, String feature, BlockBehaviour.Properties properties) {
        super(properties);
        this.glistering = glistering;
        this.feature = feature;
        BlockState state = this.stateDefinition.any();
        for (BooleanProperty corner : CORNERS) {
            state = state.setValue(corner, true);
        }
        this.registerDefaultState(state);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(CORNERS);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPES[mask(state)];
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player,
            BlockHitResult hitResult) {
        if (!BetterVanillaConfig.enabled(feature) || !player.canEat(false)) {
            return InteractionResult.PASS;
        }
        if (level.isClientSide()) {
            return InteractionResult.SUCCESS;
        }
        int index = nearestPresentCorner(state, hitResult.getLocation(), pos);
        if (index < 0) {
            return InteractionResult.PASS;
        }

        player.getFoodData().eat(NUTRITION_PER_CORNER, SATURATION_PER_CORNER);
        if (glistering) {
            player.heal(2.0F);
        }
        level.playSound(null, pos, SoundEvents.GENERIC_EAT, SoundSource.BLOCKS, 1.0F, 1.0F);

        BlockState remaining = state.setValue(CORNERS[index], false);
        if (mask(remaining) == 0) {
            level.removeBlock(pos, false);
        } else {
            level.setBlock(pos, remaining, Block.UPDATE_ALL);
        }
        return InteractionResult.SUCCESS;
    }

    /** Returns the index of the present corner closest to the hit point, or -1 when none is left. */
    private static int nearestPresentCorner(BlockState state, Vec3 hit, BlockPos pos) {
        double hx = hit.x - pos.getX();
        double hy = hit.y - pos.getY();
        double hz = hit.z - pos.getZ();
        int best = -1;
        double bestDistance = Double.MAX_VALUE;
        for (int i = 0; i < 8; i++) {
            if (!state.getValue(CORNERS[i])) {
                continue;
            }
            double cx = ((i & 1) * 8 + 4) / 16.0;
            double cy = (((i >> 1) & 1) * 8 + 4) / 16.0;
            double cz = (((i >> 2) & 1) * 8 + 4) / 16.0;
            double distance = (hx - cx) * (hx - cx) + (hy - cy) * (hy - cy) + (hz - cz) * (hz - cz);
            if (distance < bestDistance) {
                bestDistance = distance;
                best = i;
            }
        }
        return best;
    }

    private static int mask(BlockState state) {
        int mask = 0;
        for (int i = 0; i < 8; i++) {
            if (state.getValue(CORNERS[i])) {
                mask |= 1 << i;
            }
        }
        return mask;
    }
}
