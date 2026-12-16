package it.bettervanilla.trainingdummy.client;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.core.Rotations;

/** The dummy's humanoid model, geometry taken from Nekoma's Fixed (64x64 texture, slim or wide arms). */
public final class TrainingDummyModel extends HumanoidModel<TrainingDummyRenderState> {
    public TrainingDummyModel(ModelPart root) {
        super(root);
    }

    /** Applies the synced pose (degrees) on top of the default animation; a missing pose leaves the part alone. */
    @Override
    public void setupAnim(TrainingDummyRenderState state) {
        super.setupAnim(state);
        applyPose(this.head, state.headPose);
        applyPose(this.body, state.bodyPose);
        applyPose(this.leftArm, state.leftArmPose);
        applyPose(this.rightArm, state.rightArmPose);
        applyPose(this.leftLeg, state.leftLegPose);
        applyPose(this.rightLeg, state.rightLegPose);
    }

    private static void applyPose(ModelPart part, Rotations pose) {
        if (pose == null) {
            return;
        }
        part.xRot = (float) Math.toRadians(pose.x());
        part.yRot = (float) Math.toRadians(pose.y());
        part.zRot = (float) Math.toRadians(pose.z());
    }

    public static LayerDefinition createLayer(boolean slim) {
        MeshDefinition mesh = HumanoidModel.createMesh(CubeDeformation.NONE, 0.0F);
        PartDefinition root = mesh.getRoot();
        CubeDeformation sleeve = CubeDeformation.NONE.extend(0.25F);

        PartDefinition leftArm;
        PartDefinition rightArm;
        if (slim) {
            leftArm = root.addOrReplaceChild("left_arm",
                    CubeListBuilder.create().texOffs(32, 48).addBox(-1.0F, -2.0F, -2.0F, 3.0F, 12.0F, 4.0F),
                    PartPose.offset(5.0F, 2.5F, 0.0F));
            rightArm = root.addOrReplaceChild("right_arm",
                    CubeListBuilder.create().texOffs(40, 16).addBox(-2.0F, -2.0F, -2.0F, 3.0F, 12.0F, 4.0F),
                    PartPose.offset(-5.0F, 2.5F, 0.0F));
            leftArm.addOrReplaceChild("left_sleeve",
                    CubeListBuilder.create().texOffs(48, 48).addBox(-1.0F, -2.0F, -2.0F, 3.0F, 12.0F, 4.0F, sleeve),
                    PartPose.ZERO);
            rightArm.addOrReplaceChild("right_sleeve",
                    CubeListBuilder.create().texOffs(40, 32).addBox(-2.0F, -2.0F, -2.0F, 3.0F, 12.0F, 4.0F, sleeve),
                    PartPose.ZERO);
        } else {
            leftArm = root.addOrReplaceChild("left_arm",
                    CubeListBuilder.create().texOffs(32, 48).addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F),
                    PartPose.offset(5.0F, 2.0F, 0.0F));
            rightArm = root.getChild("right_arm");
            leftArm.addOrReplaceChild("left_sleeve",
                    CubeListBuilder.create().texOffs(48, 48).addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, sleeve),
                    PartPose.ZERO);
            rightArm.addOrReplaceChild("right_sleeve",
                    CubeListBuilder.create().texOffs(40, 32).addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, sleeve),
                    PartPose.ZERO);
        }

        PartDefinition leftLeg = root.addOrReplaceChild("left_leg",
                CubeListBuilder.create().texOffs(16, 48).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F),
                PartPose.offset(1.9F, 12.0F, 0.0F));
        PartDefinition rightLeg = root.getChild("right_leg");
        leftLeg.addOrReplaceChild("left_pants",
                CubeListBuilder.create().texOffs(0, 48).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, sleeve),
                PartPose.ZERO);
        rightLeg.addOrReplaceChild("right_pants",
                CubeListBuilder.create().texOffs(0, 32).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, sleeve),
                PartPose.ZERO);

        root.getChild("body").addOrReplaceChild("jacket",
                CubeListBuilder.create().texOffs(16, 32).addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, sleeve),
                PartPose.ZERO);

        return LayerDefinition.create(mesh, 64, 64);
    }
}
