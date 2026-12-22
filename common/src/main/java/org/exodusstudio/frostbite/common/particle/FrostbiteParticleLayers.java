package org.exodusstudio.frostbite.common.particle;

import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import net.minecraft.client.renderer.pipeline.variant.ParticleRenderPipelineVariant;
import net.minecraft.client.renderer.texture.TextureAtlas;

public final class FrostbiteParticleLayers {
    public static final SingleQuadParticle.Layer SNOW = new SingleQuadParticle.Layer(
            false,
            TextureAtlas.LOCATION_PARTICLES,
            s -> RenderPipelines.particle(
                    new RenderPipelines.ParticleParameters(ParticleRenderPipelineVariant.TRANSLUCENT, s)));

    private FrostbiteParticleLayers() {
    }
}
