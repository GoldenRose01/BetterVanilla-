package it.bettervanilla.trainingdummy.client;

import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.core.Rotations;
import net.minecraft.world.item.component.ResolvableProfile;

/** Per-frame data the dummy renderer needs: its variant, skin profile and limb poses. */
public final class TrainingDummyRenderState extends HumanoidRenderState {
    public boolean zombie;
    /** Whether the dummy wears a skin (a name or a player head) instead of the default look. */
    public boolean hasSkin;
    public boolean slim;
    public ResolvableProfile profile;

    public Rotations headPose;
    public Rotations bodyPose;
    public Rotations leftArmPose;
    public Rotations rightArmPose;
    public Rotations leftLegPose;
    public Rotations rightLegPose;
}
