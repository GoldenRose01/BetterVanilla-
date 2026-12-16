package it.bettervanilla.trainingdummy;

import com.google.gson.JsonObject;
import it.bettervanilla.core.BetterVanillaConfig;
import it.bettervanilla.core.CreativeTabItems;
import it.bettervanilla.core.command.FeatureCommands;
import it.bettervanilla.core.command.GameSetCommands;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;

/**
 * Training dummy feature. A carved pumpkin on a hay bale summons the dummy; the dummy item places it by hand.
 * The feature switch {@code training_dummy} gates summoning, hits and redstone output.
 */
public final class TrainingDummyMod implements ModInitializer {
    public static final String FEATURE = "training_dummy";
    private static final Identifier ID = Identifier.fromNamespaceAndPath("elevators", FEATURE);
    private static Item item;
    private static EntityType<TrainingDummyEntity> entityType;
    private static SimpleParticleType numberParticle;

    @Override
    public void onInitialize() {
        JsonObject defaults = new JsonObject();
        defaults.addProperty(FEATURE, false);
        BetterVanillaConfig.register(defaults);
        GameSetCommands.addBranch(FEATURE, () -> FeatureCommands.toggle(FEATURE));

        ResourceKey<EntityType<?>> entityKey = ResourceKey.create(Registries.ENTITY_TYPE, ID);
        entityType = Registry.register(BuiltInRegistries.ENTITY_TYPE, entityKey,
                EntityType.Builder.<TrainingDummyEntity>of(TrainingDummyEntity::new, MobCategory.MISC)
                        .sized(0.6F, 1.8F)
                        .clientTrackingRange(10)
                        .build(entityKey));
        FabricDefaultAttributeRegistry.register(entityType, TrainingDummyEntity.createAttributes());

        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, ID);
        item = Registry.register(BuiltInRegistries.ITEM, key, new TrainingDummyItem(new Item.Properties().setId(key)));
        CreativeTabItems.addTo("functional_blocks", item);

        // The floating damage number of a hit (Nekoma's NUMBER particle); the client supplies its provider.
        numberParticle = Registry.register(BuiltInRegistries.PARTICLE_TYPE, ID.withPath(FEATURE + "_number"),
                FabricParticleTypes.simple());
    }

    /** Whether the feature is switched on. Summoning, hits and the redstone output all check this. */
    public static boolean enabled() {
        return BetterVanillaConfig.enabled(FEATURE);
    }

    public static Item item() {
        return item;
    }

    public static EntityType<TrainingDummyEntity> entityType() {
        return entityType;
    }

    public static SimpleParticleType numberParticle() {
        return numberParticle;
    }

    /**
     * Called when a carved pumpkin is placed: if it sits on a hay bale, the pumpkin and hay are consumed and a
     * dummy stands in their place, facing the way the pumpkin faced.
     *
     * @return true if a dummy was summoned and the vanilla golem check must stop
     */
    public static boolean trySummon(Level level, BlockPos pumpkinPos) {
        if (!(level instanceof ServerLevel serverLevel) || !enabled()) {
            return false;
        }
        BlockPos hayPos = pumpkinPos.below();
        if (!level.getBlockState(pumpkinPos).is(Blocks.CARVED_PUMPKIN)
                || !level.getBlockState(hayPos).is(Blocks.HAY_BLOCK)) {
            return false;
        }
        Direction facing = level.getBlockState(pumpkinPos).getValue(HorizontalDirectionalBlock.FACING);
        TrainingDummyEntity dummy = new TrainingDummyEntity(entityType, serverLevel);
        dummy.snapTo(hayPos.getX() + 0.5, hayPos.getY() + 0.05, hayPos.getZ() + 0.5, facing.toYRot(), 0.0F);
        level.setBlock(pumpkinPos, Blocks.AIR.defaultBlockState(), 3);
        level.setBlock(hayPos, Blocks.AIR.defaultBlockState(), 3);
        serverLevel.addFreshEntity(dummy);
        return true;
    }
}
