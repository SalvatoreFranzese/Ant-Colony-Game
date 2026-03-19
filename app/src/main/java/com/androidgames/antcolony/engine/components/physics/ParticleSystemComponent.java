package com.androidgames.antcolony.engine.components.physics;

import android.util.ArraySet;

import com.google.fpl.liquidfun.ParticleFlag;
import com.google.fpl.liquidfun.ParticleGroup;
import com.google.fpl.liquidfun.ParticleGroupDef;
import com.google.fpl.liquidfun.ParticleGroupFlag;
import com.google.fpl.liquidfun.ParticleSystemDef;
import com.google.fpl.liquidfun.PolygonShape;

import java.nio.ByteBuffer;
import java.util.ArrayList;

/**
 * Physics component responsible for creating and managing a LiquidFun ParticleSystem.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public final class ParticleSystemComponent extends PhysicsComponent {

    /**
     * Group flag for solid particle groups.
     */
    public static final int GROUP_SOLID = ParticleGroupFlag.solidParticleGroup;

    /**
     * Group flag for rigid particle groups.
     */
    public static final int GROUP_RIGID = ParticleGroupFlag.rigidParticleGroup;

    /**
     * Particle flag for water-like behaviour.
     */
    public static final int PARTICLE_WATER = ParticleFlag.waterParticle;

    /**
     * Particle flag for static wall-like behavior.
     */
    public static final int PARTICLE_WALL = ParticleFlag.wallParticle;

    /**
     * Particle flag for spring-like elastic force.
     */
    public static final int PARTICLE_SPRING = ParticleFlag.springParticle;

    /**
     * Particle flag for highly elastic behaviour.
     */
    public static final int PARTICLE_ELASTIC = ParticleFlag.elasticParticle;

    /**
     * Particle flag for viscous fluid behaviour.
     */
    public static final int PARTICLE_VISCOUS = ParticleFlag.viscousParticle;

    /**
     * Collection of particle groups definitions waiting to be created in the next frame.
     */
    private final ArrayList<ParticleGroupDef> pendingGroupDefs = new ArrayList<>(4);

    /**
     * Particle groups currently active in the system.
     */
    private final ArraySet<ParticleGroup> activeGroups = new ArraySet<>(4);

    /**
     * Reference to the LiquidFun particle system.
     */
    private com.google.fpl.liquidfun.ParticleSystem particleSystem;

    /**
     * Radius of each particle in world units.
     */
    private float particleRadius = 0.2f;

    @Override
    public void onBeginPlay() {
        super.onBeginPlay();

        ParticleSystemDef particleSystemDef = new ParticleSystemDef();
        particleSystemDef.setRadius(particleRadius);

        particleSystem = getWorld().createParticleSystem(particleSystemDef);
        particleSystemDef.delete();

        // Create any particle groups that were defined before the system existed
        for (ParticleGroupDef groupDef : pendingGroupDefs) {
            ParticleGroup particleGroup = particleSystem.createParticleGroup(groupDef);
            activeGroups.add(particleGroup);
            groupDef.delete();
        }

        pendingGroupDefs.clear();
    }

    @Override
    public void onRemove() {
        super.onRemove();

        for (ParticleGroupDef groupDef : pendingGroupDefs)
            groupDef.delete();

        for (ParticleGroup group : activeGroups)
            group.delete();

        if (particleSystem != null) {
            getWorld().destroyParticleSystem(particleSystem);
            particleSystem = null;
        }

        pendingGroupDefs.clear();
        activeGroups.clear();
    }

    /**
     * Add a new particle group to the system.
     *
     * @param x             center X position in world units
     * @param y             center Y position in world units
     * @param width         box width
     * @param height        box height
     * @param groupFlags    group behavior flag (e.g. {@link #GROUP_SOLID})
     * @param particleFlags particle behaviour flags (e.g. {@link #PARTICLE_WATER})
     */
    public void createParticleGroup(float x, float y, float width, float height, int groupFlags, int particleFlags) {
        PolygonShape box = new PolygonShape();
        box.setAsBox(width / 2, height / 2);

        ParticleGroupDef particleGroupDef = new ParticleGroupDef();
        particleGroupDef.setShape(box);
        particleGroupDef.setPosition(x, y);
        particleGroupDef.setGroupFlags(groupFlags);
        particleGroupDef.setFlags(particleFlags);

        if (particleSystem == null)
            pendingGroupDefs.add(particleGroupDef);
        else {
            ParticleGroup particleGroup = particleSystem.createParticleGroup(particleGroupDef);
            activeGroups.add(particleGroup);

            particleGroupDef.delete();
            box.delete();
        }
    }

    /**
     * Add a new particle group to the system.
     *
     * @param x             center X position in world units
     * @param y             center Y position in world units
     * @param width         box width
     * @param height        box height
     * @param groupFlags    group behavior flag (e.g. {@link #GROUP_SOLID})
     * @param particleFlags particle behaviour flags (e.g. {@link #PARTICLE_WATER})
     * @param lifeTime      the lifetime of the particle group in seconds. After this time, particles are automatically removed.
     */
    public void createParticleGroup(float x, float y, float width, float height, int groupFlags, int particleFlags, float lifeTime) {
        PolygonShape box = new PolygonShape();
        box.setAsBox(width / 2, height / 2);

        ParticleGroupDef particleGroupDef = new ParticleGroupDef();
        particleGroupDef.setShape(box);
        particleGroupDef.setPosition(x, y);
        particleGroupDef.setGroupFlags(groupFlags);
        particleGroupDef.setFlags(particleFlags);
        particleGroupDef.setLifetime(lifeTime);

        if (particleSystem == null)
            pendingGroupDefs.add(particleGroupDef);
        else {
            ParticleGroup particleGroup = particleSystem.createParticleGroup(particleGroupDef);
            activeGroups.add(particleGroup);

            particleGroupDef.delete();
            box.delete();
        }
    }

    /**
     * Returns the total number of particles currently
     * contained in the particle system.
     *
     * @return particle count
     */
    public int getParticleCount() {
        return particleSystem == null ? 0 : particleSystem.getParticleCount();
    }

    /**
     * Copies particle position data into a buffer.
     *
     * @param statIndex     starting particle index
     * @param particleCount number of particles to copy
     * @param buffer        destination buffer
     */
    public void copyPositionBuffer(int statIndex, int particleCount, ByteBuffer buffer) {
        if (particleSystem != null)
            particleSystem.copyPositionBuffer(statIndex, particleCount, buffer);
    }

    /**
     * Returns the radius used for particles.
     *
     * @return particle radius
     */
    public float getParticleRadius() {
        return particleRadius;
    }

    /**
     * Sets the radius used for particles.
     *
     * @param particleRadius new particle radius
     */
    public void setParticleRadius(float particleRadius) {
        this.particleRadius = particleRadius;

        if (particleSystem != null) particleSystem.setRadius(particleRadius);
    }
}
