package com.androidgames.antcolony.engine.components.physics.joints;

import com.androidgames.antcolony.engine.components.physics.RigidBody;
import com.google.fpl.liquidfun.DistanceJointDef;
import com.google.fpl.liquidfun.World;

/**
 * DistanceJoint connects two rigid bodies, maintaining a fixed distance between them.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public final class DistantJoint extends PhysicsJoint {

    /**
     * Desired length between the two rigid bodies.
     */
    private float length;

    /**
     * Damping ratio for spring-like behavior.
     */
    private float dampingRatio;

    /**
     * Frequency in Hertz for oscillation behavior.
     */
    private float frequency;

    private DistantJoint() {
    }

    /**
     * Factory method to create a distance joint.
     *
     * @param anchorBody   the second rigid body to attach
     * @param length       desired distance between the bodies
     * @param dampingRatio damping ratio for spring effect (0 = no damping)
     * @param frequency    frequency in Hz for oscillation
     * @return a new {@link DistantJoint} instance
     */
    public static DistantJoint createJoint(RigidBody anchorBody, float length, float dampingRatio, float frequency) {
        DistantJoint distantJoint = new DistantJoint();
        distantJoint.setRigidBodyB(anchorBody);
        distantJoint.setLength(length);
        distantJoint.setDampingRatio(dampingRatio);
        distantJoint.setFrequency(frequency);
        return distantJoint;
    }

    /**
     * Creates the native LiquidFun distance joint in the given physics World.
     *
     * @param world the physics world
     */
    @Override
    public void create(World world) {
        DistanceJointDef distanceJointDef = new DistanceJointDef();

        distanceJointDef.setBodyA(getRigidBodyA().getBody());
        distanceJointDef.setBodyB(getRigidBodyB().getBody());
        distanceJointDef.setLocalAnchorA(0f, 0f);
        distanceJointDef.setLocalAnchorB(0f, 0f);
        distanceJointDef.setLength(length);
        distanceJointDef.setDampingRatio(dampingRatio);
        distanceJointDef.setFrequencyHz(frequency);

        setNativeJoint(world.createJoint(distanceJointDef));
        getNativeJoint().setUserData(this);

        distanceJointDef.delete();
    }

    /**
     * Returns the desired distance between the two rigid bodies.
     */
    public float getLength() {
        return length;
    }

    /**
     * Sets the desired distance between the two rigid bodies.
     *
     * @param length distance in world units
     */
    public void setLength(float length) {
        this.length = length;
    }

    /**
     * Returns the damping ratio for the spring-like behavior.
     */
    public float getDampingRatio() {
        return dampingRatio;
    }

    /**
     * Sets the damping ratio for the spring-like behavior.
     *
     * @param dampingRatio value between 0 (no damping) and 1 (critical damping)
     */
    public void setDampingRatio(float dampingRatio) {
        this.dampingRatio = Math.max(0f, Math.min(dampingRatio, 1f));
    }

    /**
     * Returns the frequency in Hertz for oscillation.
     */
    public float getFrequency() {
        return frequency;
    }

    /**
     * Sets the frequency in Hertz for oscillation.
     *
     * @param frequency frequency in Hz
     */
    public void setFrequency(float frequency) {
        this.frequency = frequency;
    }
}
