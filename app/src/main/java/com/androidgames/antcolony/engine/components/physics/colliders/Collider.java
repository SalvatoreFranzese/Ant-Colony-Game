package com.androidgames.antcolony.engine.components.physics.colliders;

import com.androidgames.antcolony.engine.components.physics.RigidBody;
import com.badlogic.androidgames.framework.Graphics;
import com.google.fpl.liquidfun.Body;
import com.google.fpl.liquidfun.Fixture;
import com.google.fpl.liquidfun.FixtureDef;
import com.google.fpl.liquidfun.Shape;

/**
 * Base class for all collider attached to a RigidBody.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public abstract class Collider {

    /**
     * Native LiquidFun fixture associated with this collider.
     */
    private Fixture fixture;

    /**
     * The RigidBody that owns this collider.
     */
    private RigidBody owner;

    /**
     * Friction coefficient of the collider. Default is 0.
     */
    private float friction;

    /**
     * Restitution (bounciness) of the collider. Default is 0.
     */
    private float restitution;

    /**
     * Density of the collider. Default is 0.
     */
    private float density;

    /**
     * Sensor colliders do not generate physical collisions but can trigger events.
     */
    protected boolean isSensor = false;

    protected Collider() {
    }

    /**
     * Creates the native LiquidFun shape for this collider.
     * Each subclass must provide the specific shape type (circle, polygon, etc.).
     */
    protected abstract Shape createColliderShape();

    /**
     * Creates a fixture on the given body using the collider's shape
     * and physical properties (friction, density, restitution, sensor).
     *
     * @param body the physics body to attach the fixture to
     */
    public final void createFixture(Body body) {
        Shape shape = createColliderShape();

        FixtureDef fixtureDef = new FixtureDef();
        fixtureDef.setShape(shape);
        fixtureDef.setFriction(friction);
        fixtureDef.setRestitution(restitution);
        fixtureDef.setDensity(density);
        fixtureDef.setIsSensor(isSensor);

        fixture = body.createFixture(fixtureDef);
        fixture.setUserData(this);

        shape.delete();
        fixtureDef.delete();
    }

    /**
     * Destroys the fixture and releases all native resources associated with this collider.
     * Also removes the reference to the owner RigidBody.
     */
    public void destroy() {
        if (fixture != null) {
            fixture.getBody().destroyFixture(fixture);
            fixture.delete();
            fixture = null;
        }

        owner = null;
    }

    /**
     * Returns the {@link RigidBody} that owns this collider.
     */
    public final RigidBody getOwner() {
        return owner;
    }

    /**
     * Sets the owner RigidBody for this collider.
     *
     * @param owner rigid body to attach
     */
    public final void setOwner(RigidBody owner) {
        this.owner = owner;
    }

    /**
     * Returns the friction coefficient of the collider.
     */
    public final float getFriction() {
        return friction;
    }

    /**
     * Sets the friction coefficient of the collider.
     *
     * @param friction friction value
     */
    public final void setFriction(float friction) {
        this.friction = friction;

        if (fixture != null)
            fixture.setFriction(friction);
    }

    /**
     * Returns the restitution (bounciness) of the collider.
     */
    public final float getRestitution() {
        return restitution;
    }

    /**
     * Sets the restitution (bounciness) of the collider.
     *
     * @param restitution restitution value
     */
    public final void setRestitution(float restitution) {
        this.restitution = restitution;

        if (fixture != null)
            fixture.setRestitution(restitution);
    }

    /**
     * Returns the density of the collider.
     *
     * @return density value
     */
    public final float getDensity() {
        return density;
    }

    /**
     * Sets the density of the collider.
     *
     * @param density density value
     */
    public final void setDensity(float density) {
        this.density = density;

        if (fixture != null)
            fixture.setDensity(density);
    }

    /**
     * Sets whether this collider should act as a sensor.
     * Sensor colliders do not generate physical collisions.
     *
     * @param sensor true to enable sensor mode
     */
    public void setIsSensor(boolean sensor) {
        this.isSensor = sensor;
        if (fixture != null) {
            fixture.setSensor(sensor);
        }
    }

    /**
     * Draw the collider for debugging purposes.
     * Each subclass must implement how its shape is rendered.
     *
     * @param graphics rendering system used to draw the collider
     */
    public abstract void show(Graphics graphics);
}