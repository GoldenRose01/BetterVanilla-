package it.bettervanilla.savanna.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;

/** Client startup for the termite: adds its model layer so the renderer can bake it. */
public final class TermiteClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModelLayerRegistry.registerModelLayer(TermiteModel.LAYER, TermiteModel::createLayer);
    }
}
