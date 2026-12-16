package it.bettervanilla.trainingdummy.client;

import com.mojang.blaze3d.vertex.PoseStack;
import it.bettervanilla.trainingdummy.TrainingDummyEntity;
import net.minecraft.client.renderer.PlayerSkinRenderCache;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.entity.ArmorModelSet;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.PlayerModelType;
import net.minecraft.world.item.component.ResolvableProfile;

/**
 * Renders the dummy with a humanoid model: its skin (wide or slim), the zombie texture, or the default texture. The
 * armour uses the dummy's own model so it follows the same pose.
 */
public final class TrainingDummyRenderer
        extends HumanoidMobRenderer<TrainingDummyEntity, TrainingDummyRenderState, TrainingDummyModel> {
    private static final Identifier TEXTURE =
            Identifier.fromNamespaceAndPath("elevators", "textures/entity/training_dummy/default.png");
    private static final Identifier ZOMBIE_TEXTURE =
            Identifier.fromNamespaceAndPath("elevators", "textures/entity/training_dummy/zombie.png");

    private final PlayerSkinRenderCache skinCache;
    private final TrainingDummyModel wideModel;
    private final TrainingDummyModel slimModel;

    public TrainingDummyRenderer(EntityRendererProvider.Context context) {
        super(context, new TrainingDummyModel(context.bakeLayer(TrainingDummyClient.LAYER)), 0.5F);
        this.wideModel = this.model;
        this.slimModel = new TrainingDummyModel(context.bakeLayer(TrainingDummyClient.SLIM_LAYER));
        this.skinCache = context.getPlayerSkinRenderCache();
        this.addLayer(new HumanoidArmorLayer<>(this,
                ArmorModelSet.bake(TrainingDummyClient.ARMOUR, context.getModelSet(), TrainingDummyModel::new),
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
        state.profile = entity.profile();
        state.hasSkin = hasSkin(state.profile);
        state.slim = state.hasSkin
                && skinCache.getOrDefault(state.profile).playerSkin().model() == PlayerModelType.SLIM;
        state.headPose = entity.getPose(TrainingDummyEntity.Part.HEAD);
        state.bodyPose = entity.getPose(TrainingDummyEntity.Part.BODY);
        state.leftArmPose = entity.getPose(TrainingDummyEntity.Part.LEFT_ARM);
        state.rightArmPose = entity.getPose(TrainingDummyEntity.Part.RIGHT_ARM);
        state.leftLegPose = entity.getPose(TrainingDummyEntity.Part.LEFT_LEG);
        state.rightLegPose = entity.getPose(TrainingDummyEntity.Part.RIGHT_LEG);
    }

    @Override
    public void submit(TrainingDummyRenderState state, PoseStack poseStack, SubmitNodeCollector collector,
                       CameraRenderState camera) {
        this.model = state.slim ? this.slimModel : this.wideModel;
        super.submit(state, poseStack, collector, camera);
    }

    @Override
    public Identifier getTextureLocation(TrainingDummyRenderState state) {
        if (state.hasSkin) {
            return skinCache.getOrDefault(state.profile).playerSkin().body().texturePath();
        }
        return state.zombie ? ZOMBIE_TEXTURE : TEXTURE;
    }

    /** A profile carries a skin when it has a name or a UUID; an empty profile is the default look. */
    private static boolean hasSkin(ResolvableProfile profile) {
        return profile.name().filter(name -> !name.isEmpty()).isPresent()
                || profile.partialProfile().id() != null;
    }
}
