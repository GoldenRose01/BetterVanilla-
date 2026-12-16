package it.bettervanilla.trainingdummy.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;

import java.util.Locale;

/**
 * The floating damage number shown above the training dummy after a hit (Nekoma's NUMBER particle). It jitters at
 * spawn, rises slowly, bobs while it lives and lasts 20 + 2 * damage ticks (at most 50).
 */
public final class NumberParticle extends Particle {
    public static final ParticleRenderType RENDER_TYPE =
            new ParticleRenderType("elevators_training_dummy_number", "number");

    private final double damage;

    NumberParticle(ClientLevel level, double x, double y, double z, double damage) {
        super(level,
                x + level.getRandom().nextGaussian() / 5.0,
                y + level.getRandom().nextGaussian() / 10.0,
                z + level.getRandom().nextGaussian() / 5.0);
        this.damage = damage;
        this.friction = 0.66F;
        this.speedUpWhenYMotionIsBlocked = true;
        this.lifetime = (int) Math.min(20.0 + damage * 2.0, 50.0);
    }

    @Override
    public void tick() {
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        this.age++;
        if (this.age >= this.lifetime) {
            this.remove();
        } else {
            this.move(0.0, 0.015, 0.0);
        }
    }

    @Override
    public ParticleRenderType getGroup() {
        return RENDER_TYPE;
    }

    /** Builds this frame's transform (relative to the camera) and text for the number. */
    Render extract(Camera camera, float partialTick) {
        PoseStack pose = new PoseStack();
        pose.pushPose();
        pose.translate(new Vec3(this.x, this.y, this.z).subtract(camera.position()));
        float t = this.age + partialTick;
        float scale = Mth.sin(Math.min(t, 8.0F) / 5.0F) * (float) Math.min(0.5 + this.damage / 10.0, 2.0);
        pose.scale(scale, scale, scale);
        return new Render(pose, String.format(Locale.ROOT, "%.1f", Math.round(this.damage * 10.0) / 10.0));
    }

    /** One number ready to be submitted: its transform and text. */
    record Render(PoseStack pose, String text) {
    }

    /** Creates a number from the server's particle; the damage arrives as the x speed. */
    public static final class Factory implements ParticleProvider<SimpleParticleType> {
        @Override
        public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z,
                                       double xSpeed, double ySpeed, double zSpeed, RandomSource random) {
            return new NumberParticle(level, x, y, z, xSpeed);
        }
    }
}
