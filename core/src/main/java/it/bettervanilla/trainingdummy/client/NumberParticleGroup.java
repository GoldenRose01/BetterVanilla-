package it.bettervanilla.trainingdummy.client;

import net.minecraft.client.Camera;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.particle.ParticleGroup;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.state.level.ParticleGroupRenderState;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

/** Draws the damage numbers as name-tag text, as Nekoma's NumberParticleRenderer does. */
public final class NumberParticleGroup extends ParticleGroup<NumberParticle> {
    /** Vanilla's full-brightness light value, so the numbers read in the dark. */
    private static final int FULL_BRIGHT = 15728880;

    public NumberParticleGroup(ParticleEngine engine) {
        super(engine);
    }

    @Override
    public ParticleGroupRenderState extractRenderState(Frustum frustum, Camera camera, float partialTick) {
        List<NumberParticle.Render> renders = new ArrayList<>(this.particles.size());
        for (NumberParticle particle : this.particles) {
            renders.add(particle.extract(camera, partialTick));
        }
        return (collector, cameraState) -> {
            for (NumberParticle.Render render : renders) {
                collector.submitNameTag(render.pose(), net.minecraft.world.phys.Vec3.ZERO, 0,
                        Component.literal(render.text()), false, FULL_BRIGHT, cameraState);
            }
        };
    }
}
