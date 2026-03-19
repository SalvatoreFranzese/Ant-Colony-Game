package com.androidgames.antcolony.engine.components.physics.joints;

import com.androidgames.antcolony.engine.components.physics.RigidBody;
import com.google.fpl.liquidfun.RevoluteJointDef;
import com.google.fpl.liquidfun.Vec2;
import com.google.fpl.liquidfun.World;

/**
 * RevoluteJoint connects two rigid bodies allowing one to rotate around the other.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public final class RevoluteJoint extends PhysicsJoint {

    /**
     * Local anchor on RigidBody A.
     */
    private Vec2 anchorA;

    /**
     * Local anchor on RigidBody B.
     */
    private Vec2 anchorB;

    /**
     * Whether the motor is enabled.
     */
    private boolean enabledMotor = false;

    /**
     * Speed of the motor in radians per second.
     */
    private float motorSpeed;

    /**
     * Maximum torque the motor can apply.
     */
    private float maxMotorTorque;

    private RevoluteJoint() {
    }

    /**
     * Creates a revolute joint connecting this body to a fixed anchor body,
     * using default anchors at (0,0) for both bodies.
     *
     * @param anchorBody the rigid body to attach as the second body
     * @return a new RevoluteJoint instance
     */
    public static RevoluteJoint createJoint(RigidBody anchorBody) {
        RevoluteJoint revoluteJoint = new RevoluteJoint();
        revoluteJoint.setRigidBodyB(anchorBody);
        revoluteJoint.setAnchorA(new Vec2(0f, 0f));
        revoluteJoint.setAnchorB(new Vec2(0f, 0f));
        return revoluteJoint;
    }

    /**
     * Creates a revolute joint connecting this body to a fixed anchor body
     * with specified local anchor points.
     *
     * @param anchorBody the rigid body to attach as the second body
     * @param anchorA    local anchor point on this body
     * @param anchorB    local anchor point on the anchor body
     * @return a new RevoluteJoint instance
     */
    public static RevoluteJoint createJoint(RigidBody anchorBody, Vec2 anchorA, Vec2 anchorB) {
        RevoluteJoint revoluteJoint = new RevoluteJoint();
        revoluteJoint.setRigidBodyB(anchorBody);
        revoluteJoint.setAnchorA(anchorA);
        revoluteJoint.setAnchorB(anchorB);
        return revoluteJoint;
    }

    /**
     * Creates the native LiquidFun revolute joint in the physics World.
     *
     * @param world the physics world
     */
    @Override
    public void create(World world) {
        RevoluteJointDef revoluteJointDef = new RevoluteJointDef();

        revoluteJointDef.setBodyA(getRigidBodyA().getBody());
        revoluteJointDef.setBodyB(getRigidBodyB().getBody());
        revoluteJointDef.setLocalAnchorA(anchorA);
        revoluteJointDef.setLocalAnchorB(anchorB);

        revoluteJointDef.setEnableMotor(enabledMotor);
        revoluteJointDef.setMotorSpeed(motorSpeed);
        revoluteJointDef.setMaxMotorTorque(maxMotorTorque);

        setNativeJoint(world.createJoint(revoluteJointDef));
        getNativeJoint().setUserData(this);

        revoluteJointDef.delete();
    }

    /**
     * Returns the local anchor on body A.
     */
    public Vec2 getAnchorA() {
        return anchorA;
    }

    /**
     * Sets the local anchor on body A.
     *
     * @param anchorA local anchor point
     */
    public void setAnchorA(Vec2 anchorA) {
        this.anchorA = anchorA;
    }

    /**
     * Returns the local anchor on body B.
     */
    public Vec2 getAnchorB() {
        return anchorB;
    }

    /**
     * Sets the local anchor on body B.
     *
     * @param anchorB local anchor point
     */
    public void setAnchorB(Vec2 anchorB) {
        this.anchorB = anchorB;
    }

    /**
     * Returns whether the motor is enabled.
     */
    public boolean isEnabledMotor() {
        return enabledMotor;
    }

    /**
     * Enables or disables the motor.
     *
     * @param enabledMotor true to enable the motor, false to disable
     */
    public void setEnabledMotor(boolean enabledMotor) {
        this.enabledMotor = enabledMotor;
    }

    /**
     * Returns the motor speed in radians per second.
     */
    public float getMotorSpeed() {
        return motorSpeed;
    }

    /**
     * Sets the motor speed in radians per second.
     *
     * @param motorSpeed desired angular speed
     */
    public void setMotorSpeed(float motorSpeed) {
        this.motorSpeed = motorSpeed;
    }

    /**
     * Returns the maximum torque the motor can apply.
     */
    public float getMaxMotorTorque() {
        return maxMotorTorque;
    }

    /**
     * Sets the maximum torque the motor can apply.
     *
     * @param maxMotorTorque maximum torque in Newton-meters
     */
    public void setMaxMotorTorque(float maxMotorTorque) {
        this.maxMotorTorque = maxMotorTorque;
    }
}
