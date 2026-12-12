package it.bettervanilla.trainingdummy.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.Identifier;

/** Client side of the training dummy: its model layers. The renderer is attached by a client mixin. */
public final class TrainingDummyClient implements ClientModInitializer {
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(Identifier.fromNamespaceAndPath("bettervanilla", "training_dummy"), "main");

    @Override
    public void onInitializeClient() {
        ModelLayerRegistry.registerModelLayer(LAYER, () -> TrainingDummyModel.createLayer(false));
    }
}
