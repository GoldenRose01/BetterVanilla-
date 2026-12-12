package it.bettervanilla.trainingdummy.client;

import it.bettervanilla.trainingdummy.TrainingDummyEntity;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.PlayerSkinRenderCache;
import net.minecraft.client.renderer.entity.ArmorModelSet;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.component.ResolvableProfile;

/** Renders the dummy with a humanoid model: its skin, the zombie texture, or the default texture. */
public final class TrainingDummyRenderer
        extends HumanoidMobRenderer<TrainingDummyEntity, TrainingDummyRenderState, TrainingDummyModel> {
    private static final Identifier TEXTURE =
            Identifier.fromNamespaceAndPath("bettervanilla", "textures/entity/training_dummy/default.png");
    private static final Identifier ZOMBIE_TEXTURE =
            Identifier.fromNamespaceAndPath("bettervanilla", "textures/entity/training_dummy/zombie.png");

    private final PlayerSkinRenderCache skinCache;

    public TrainingDummyRenderer(EntityRendererProvider.Context context) {
        super(context, new TrainingDummyModel(context.bakeLayer(TrainingDummyClient.LAYER)), 0.5F);
        this.skinCache = context.getPlayerSkinRenderCache();
        this.addLayer(new HumanoidArmorLayer<>(this,
                ArmorModelSet.bake(ModelLayers.PLAYER_ARMOR, context.getModelSet(), TrainingDummyModel::new),
                context.getEquipmentRenderer()));
    }

    @Override
    public TrainingDummyRenderState createRenderState() {
        return new TrainingDummyRenderState();
    }

    @Override
    public void extractRenderState(TrainingDummyEntity entity, TrainingDummyRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);
        state.zombie = entity.isZombie();
        state.playerName = entity.playerName();
    }

    @Override
    public Identifier getTextureLocation(TrainingDummyRenderState state) {
        if (!state.playerName.isEmpty()) {
            return skinCache.getOrDefault(ResolvableProfile.createUnresolved(state.playerName))
                    .playerSkin().body().texturePath();
        }
        return state.zombie ? ZOMBIE_TEXTURE : TEXTURE;
    }
}
