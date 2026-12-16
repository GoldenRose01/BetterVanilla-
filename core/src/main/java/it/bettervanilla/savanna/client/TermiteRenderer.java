package it.bettervanilla.savanna.client;

import it.bettervanilla.savanna.Termite;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

/** Draws a termite with {@link TermiteModel}. Registered by {@code EntityRenderersMixin}. */
public final class TermiteRenderer extends MobRenderer<Termite, LivingEntityRenderState, TermiteModel> {
    private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath("bettervanilla",
            "textures/entity/termite.png");

    public TermiteRenderer(EntityRendererProvider.Context context) {
        super(context, new TermiteModel(context.bakeLayer(TermiteModel.LAYER)), 0.2F);
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        return TEXTURE;
    }
}
