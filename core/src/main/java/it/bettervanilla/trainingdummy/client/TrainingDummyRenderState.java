package it.bettervanilla.trainingdummy.client;

import net.minecraft.client.renderer.entity.state.HumanoidRenderState;

/** Per-frame data the dummy renderer needs: whether it is a zombie and whose skin it wears. */
public final class TrainingDummyRenderState extends HumanoidRenderState {
    public boolean zombie;
    public String playerName = "";
}
