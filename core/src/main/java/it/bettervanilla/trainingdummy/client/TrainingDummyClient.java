package it.bettervanilla.trainingdummy.client;

import it.bettervanilla.trainingdummy.TrainingDummyMod;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleGroupRegistry;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.renderer.entity.ArmorModelSet;
import net.minecraft.resources.Identifier;

/**
 * Client side of the training dummy: its model layers (body, slim body and the four armour slots), and its damage
 * number particle. The renderer itself is attached by a client mixin.
 */
public final class TrainingDummyClient implements ClientModInitializer {
    /** The wide-armed body model (default for most skins). */
    public static final ModelLayerLocation LAYER = layer("training_dummy", "main");
    /** The slim-armed body model, used when the worn skin is a slim (Alex) skin. */
    public static final ModelLayerLocation SLIM_LAYER = layer("training_dummy", "slim");

    /** The armour of the dummy per slot, built from the vanilla humanoid armour parts as Nekoma does. */
    public static final ArmorModelSet<ModelLayerLocation> ARMOUR = new ArmorModelSet<>(
            layer("training_dummy_armor", "head"),
            layer("training_dummy_armor", "chest"),
            layer("training_dummy_armor", "legs"),
            layer("training_dummy_armor", "feet"));

    @Override
    public void onInitializeClient() {
        ModelLayerRegistry.registerModelLayer(LAYER, () -> TrainingDummyModel.createLayer(false));
        ModelLayerRegistry.registerModelLayer(SLIM_LAYER, () -> TrainingDummyModel.createLayer(true));

        // Inner (0.5) and outer (1.0) armour deformations, as in vanilla's humanoid armour.
        ArmorModelSet<MeshDefinition> meshes =
                HumanoidModel.createArmorMeshSet(new CubeDeformation(0.5F), new CubeDeformation(1.0F));
        ArmorModelSet<LayerDefinition> layers = meshes.map(mesh -> LayerDefinition.create(mesh, 64, 32));
        register(ARMOUR.head(), layers.head());
        register(ARMOUR.chest(), layers.chest());
        register(ARMOUR.legs(), layers.legs());
        register(ARMOUR.feet(), layers.feet());

        ParticleProviderRegistry.getInstance().register(TrainingDummyMod.numberParticle(), new NumberParticle.Factory());
        ParticleGroupRegistry.register(NumberParticle.RENDER_TYPE, NumberParticleGroup::new);
    }

    private static ModelLayerLocation layer(String name, String variant) {
        return new ModelLayerLocation(Identifier.fromNamespaceAndPath("elevators", name), variant);
    }

    private static void register(ModelLayerLocation location, LayerDefinition definition) {
        ModelLayerRegistry.registerModelLayer(location, () -> definition);
    }
}
