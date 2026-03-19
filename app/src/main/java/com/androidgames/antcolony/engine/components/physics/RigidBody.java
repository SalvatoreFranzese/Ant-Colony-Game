package com.androidgames.antcolony.engine.components.physics;

import com.androidgames.antcolony.engine.components.physics.colliders.Collider;
import com.androidgames.antcolony.engine.components.physics.joints.PhysicsJoint;
import com.androidgames.antcolony.engine.enums.BodyType;
import com.badlogic.androidgames.framework.Graphics;
import com.google.fpl.liquidfun.Body;
import com.google.fpl.liquidfun.BodyDef;
import com.google.fpl.liquidfun.Vec2;

import java.util.ArrayList;

/**
 * Represents a physical body in the physics world.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public final class RigidBody extends PhysicsComponent {

    /**
     * All colliders attached to this RigidBody.
     */
    private final ArrayList<Collider> colliders = new ArrayList<>(2);

    /**
     * All joints attached to this RigidBody.
     */
    private final ArrayList<PhysicsJoint> joints = new ArrayList<>(2);

    /**
     * Native LiquidFun body instance.
     */
    private Body body;

    /**
     * RigidBody type: STATIC, DYNAMIC or KINEMATIC.
     */
    private BodyType type = BodyType.DYNAMIC;

    /**
     * Enables sleeping mode for dynamic bodies.
     * <p>
     * When enabled, the body automatically goes to sleep when inactive
     * and wakes up again when a collision or force occurs.
     */
    private boolean isSleepingAllowed = false;

    /**
     * Creates the LiquidFun body using the GameObject transform and
     * initializes its colliders and joints.
     */
    @Override
    public void onBeginPlay() {
        super.onBeginPlay();

        BodyDef bodyDef = new BodyDef();
        bodyDef.setPosition(getOwner().getX(), getOwner().getY());
        bodyDef.setAngle((float) Math.toRadians(getOwner().getAngle()));
        bodyDef.setType(toLiquidFunType(type));

        body = getWorld().createBody(bodyDef);

        for (Collider collider : colliders)
            collider.createFixture(body);

        for (PhysicsJoint joint : joints) {
            joint.create(getWorld());
            joint.getRigidBodyB().joints.add(joint);
        }

        body.setUserData(this);
        body.setSleepingAllowed(isSleepingAllowed);

        bodyDef.delete();
    }

    @Override
    public void update(float deltaTime) {
        if (body == null) return;

        // Synchronizes the owner GameObject transform with the current transform of the physics body.
        getOwner().setTransform(body.getPositionX(), body.getPositionY(), (float) Math.toDegrees(body.getAngle()));
    }

    /**
     * Sets the body type: STATIC, DYNAMIC or KINEMATIC.
     *
     * @param type desired BodyType for this RigidBody
     */
    public void setType(BodyType type) {
        this.type = type;

        if (body == null)
            return;

        body.setType(toLiquidFunType(type));
        body.setSleepingAllowed(isSleepingAllowed);
    }

    /**
     * Converts BodyType into the equivalent used by LiquidFun.
     */
    private com.google.fpl.liquidfun.BodyType toLiquidFunType(BodyType type) {
        switch (type) {
            case DYNAMIC:
                return com.google.fpl.liquidfun.BodyType.dynamicBody;
            case KINEMATIC:
                return com.google.fpl.liquidfun.BodyType.kinematicBody;
            case STATIC:
            default:
                return com.google.fpl.liquidfun.BodyType.staticBody;
        }
    }

    /**
     * Enables or disables sleeping mode for dynamic bodies.
     * Sleeping bodies will automatically go to standby when idle.
     *
     */
    public void setSleepingAllowed(boolean isSleepingAllowed) {
        this.isSleepingAllowed = isSleepingAllowed;

        if (body != null)
            body.setSleepingAllowed(isSleepingAllowed);
    }

    /**
     * Adds a collider to this RigidBody.
     */
    public <T extends Collider> T addCollider(T collider) {
        if (collider.getOwner() == this)
            return collider;

        if (collider.getOwner() != null)
            throw new IllegalStateException("Collider is already attached to another RigidBody");

        collider.setOwner(this);
        colliders.add(collider);

        if (body != null)
            collider.createFixture(body);

        return collider;
    }

    /**
     * Adds a joint to this RigidBody.
     */
    public <T extends PhysicsJoint> T addJoint(T joint) {
        joint.setRigidBodyA(this);
        joints.add(joint);

        if (getWorld() != null && joint.getRigidBodyB() != null) {
            joint.create(getWorld());
            joint.getRigidBodyB().joints.add(joint);
        }

        return joint;
    }

    /**
     * Removes a joint from this rigid body and the physics world.
     */
    public void removeJoint(PhysicsJoint joint) {
        if (joint == null || joint.getNativeJoint() == null) return;

        if (getWorld() != null)
            getWorld().destroyJoint(joint.getNativeJoint());

        this.joints.remove(joint);

        if (joint.getRigidBodyB() != null)
            joint.getRigidBodyB().joints.remove(joint);

        joint.setNativeJoint(null);
        joint.setRigidBodyA(null);
        joint.setRigidBodyB(null);
    }

    /**
     * Removes all joints attached to this rigid body.
     */
    public void removeAllJoints() {
        // Reverse iteration to avoid changes to the list during removal
        for (int i = joints.size() - 1; i >= 0; i--) {
            removeJoint(joints.get(i));
        }
    }

    /**
     * Returns the LiquidFun physics body.
     */
    public Body getBody() {
        return body;
    }

    /**
     * Returns the X coordinate of the body's position.
     */
    public float getBodyPositionX() {
        return body != null ? body.getPositionX() : 0f;
    }

    /**
     * Returns the Y coordinate of the body's position.
     */
    public float getBodyPositionY() {
        return body != null ? body.getPositionY() : 0f;
    }

    /**
     * Returns the body's rotation angle in radians.
     */
    public float getBodyAngle() {
        return body != null ? body.getAngle() : 0f;
    }

    /**
     * Sets the body's position while keeping its current angle.
     *
     * @param x position X
     * @param y position Y
     */
    public void setBodyTransform(float x, float y) {
        if (body != null)
            body.setTransform(x, y, body.getAngle());
    }

    /**
     * Sets the body's position and rotation angle.
     *
     * @param x     position X
     * @param y     position Y
     * @param angle rotation angle in degrees
     */
    public void setBodyTransform(float x, float y, float angle) {
        if (body != null)
            body.setTransform(x, y, (float) Math.toRadians(angle));
    }

    /**
     * Returns the body's linear velocity.
     */
    public Vec2 getLinearVelocity() {
        return body != null ? body.getLinearVelocity() : new Vec2(0.0f, 0.0f);
    }

    /**
     * Sets the body's linear velocity.
     *
     * @param vec velocity vector to apply
     */
    public void setLinearVelocity(Vec2 vec) {
        if (body != null)
            body.setLinearVelocity(vec);
    }

    /**
     * Returns the X component of the body's linear velocity.
     */
    public float getLinearVelocityX() {
        return body != null ? body.getLinearVelocity().getX() : 0f;
    }

    /**
     * Returns the Y component of the body's linear velocity.
     */
    public float getLinearVelocityY() {
        return body != null ? body.getLinearVelocity().getY() : 0f;
    }

    /**
     * Applies a linear impulse to the body at a specific point.
     *
     * @param impulse impulse vector
     * @param point   point of application
     * @param wake    true to wake the body if it is sleeping
     */
    public void applyLinearImpulse(Vec2 impulse, Vec2 point, boolean wake) {
        if (body != null)
            body.applyLinearImpulse(impulse, point, wake);
    }

    /**
     * Applies an angular impulse to the body.
     *
     * @param impulse angular impulse value
     * @param wake    true to wake the body if it is sleeping
     */
    public void applyAngularImpulse(float impulse, boolean wake) {
        if (body != null)
            body.applyAngularImpulse(impulse, wake);
    }

    /**
     * Applies a linear force to the body at a specific point.
     * The force affects only the next simulation step.
     *
     * @param force force vector
     * @param point point of application
     * @param wake  true to wake the body if it is sleeping
     */
    public void applyForce(Vec2 force, Vec2 point, boolean wake) {
        if (body != null)
            body.applyForce(force, point, wake);
    }

    /**
     * Applies a torque to the body.
     * The torque affects only the next simulation step.
     *
     * @param torque torque value
     * @param wake   true to wake the body if it is sleeping
     */
    public void applyTorque(float torque, boolean wake) {
        if (body != null)
            body.applyTorque(torque, wake);
    }

    @Override
    public void onRemove() {
        super.onRemove();

        for (Collider collider : colliders)
            collider.destroy();
        colliders.clear();

        removeAllJoints();

        if (body != null)
            getWorld().destroyBody(body);

        setWorld(null);
        body = null;
        isSleepingAllowed = true;
    }

    /**
     * Draws debug shapes for all attached colliders.
     *
     * @param graphics graphics context used for rendering
     */
    @Override
    public void drawDebugColliders(Graphics graphics) {
        super.drawDebugColliders(graphics);

        for (Collider collider : colliders)
            collider.show(graphics);
    }
}
