package it.bettervanilla.savanna.client;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

/** The termite's body: a segmented box with six short legs. Textured with a 32x32 sheet. */
public final class TermiteModel extends EntityModel<LivingEntityRenderState> {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(
            Identifier.fromNamespaceAndPath("bettervanilla", "termite"), "main");

    public TermiteModel(ModelPart root) {
        super(root);
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body",
                CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -3.0F, -4.0F, 6.0F, 5.0F, 8.0F),
                PartPose.offset(0.0F, 22.0F, 0.0F));
        body.addOrReplaceChild("head",
                CubeListBuilder.create().texOffs(0, 14).addBox(-2.0F, -2.0F, -4.0F, 4.0F, 4.0F, 4.0F),
                PartPose.offset(0.0F, -1.0F, -4.0F));
        for (int i = 0; i < 3; i++) {
            float z = -2.0F + i * 2.0F;
            root.addOrReplaceChild("leg_left_" + i,
                    CubeListBuilder.create().texOffs(0, 22).addBox(0.0F, -1.0F, -1.0F, 3.0F, 2.0F, 2.0F),
                    PartPose.offset(3.0F, 22.0F, z));
            root.addOrReplaceChild("leg_right_" + i,
                    CubeListBuilder.create().texOffs(0, 22).addBox(-3.0F, -1.0F, -1.0F, 3.0F, 2.0F, 2.0F),
                    PartPose.offset(-3.0F, 22.0F, z));
        }
        return LayerDefinition.create(mesh, 32, 32);
    }
}
