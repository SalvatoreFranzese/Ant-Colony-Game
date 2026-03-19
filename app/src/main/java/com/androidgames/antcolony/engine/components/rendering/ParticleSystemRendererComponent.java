package com.androidgames.antcolony.engine.components.rendering;

import com.androidgames.antcolony.engine.components.physics.ParticleSystemComponent;
import com.badlogic.androidgames.framework.Graphics;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * Render component that draws particles from a ParticleSystemComponent.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public final class ParticleSystemRendererComponent extends RendererComponent {

    /**
     * Reference to the particle system component.
     */
    private ParticleSystemComponent particleSystemComponent;

    /**
     * Maximum number of particles that can be rendered in one frame.
     */
    private static final int MAX_PARTICLE_COUNT = 2000;

    /**
     * Number of bytes needed to store one particle's position.
     */
    private static final int BYTES_PER_PARTICLE = 8;

    /**
     * Colour used to draw particles (default white).
     */
    private int color = android.graphics.Color.WHITE;

    /**
     * Buffer used to store particle positions.
     */
    private ByteBuffer particlePositionsBuffer;

    @Override
    public void onBeginPlay() {
        super.onBeginPlay();

        particlePositionsBuffer = ByteBuffer.allocateDirect(MAX_PARTICLE_COUNT * BYTES_PER_PARTICLE);
        particlePositionsBuffer.order(ByteOrder.nativeOrder());
    }

    @Override
    public void render(float deltaTime, Graphics graphics) {
        if (particleSystemComponent == null) return;

        // Prevent buffer overflow
        int particleCount = Math.min(particleSystemComponent.getParticleCount(), MAX_PARTICLE_COUNT);
        if (particleCount <= 0) return;

        float particleRadius = particleSystemComponent.getParticleRadius();

        particlePositionsBuffer.clear();
        particleSystemComponent.copyPositionBuffer(0, particleCount, particlePositionsBuffer);
        particlePositionsBuffer.rewind();
        particlePositionsBuffer.limit(particleCount * BYTES_PER_PARTICLE);

        // Extract positions from the buffer
        for (int i = 0; i < particleCount; i++) {
            float x = particlePositionsBuffer.getFloat();
            float y = -particlePositionsBuffer.getFloat();

            graphics.drawCircle(x, y, particleRadius, color);
        }
    }

    @Override
    public void onRemove() {
        super.onRemove();

        particleSystemComponent = null;
        particlePositionsBuffer.clear();
    }

    /**
     * Links this render to a particle system component.
     *
     * @param particleSystemComponent the source particle system
     */
    public void setParticleSystemComponent(ParticleSystemComponent particleSystemComponent) {
        this.particleSystemComponent = particleSystemComponent;
    }

    /**
     * Sets the colour used to draw the particles.
     */
    public void setColor(int color) {
        this.color = color;
    }
}
