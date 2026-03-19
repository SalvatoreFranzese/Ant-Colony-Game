package com.androidgames.antcolony.engine.components.physics.joints;

import com.androidgames.antcolony.engine.components.physics.RigidBody;
import com.google.fpl.liquidfun.PrismaticJointDef;
import com.google.fpl.liquidfun.Vec2;
import com.google.fpl.liquidfun.World;

/**
 * PrismaticJoint allows one rigid body to slide along a specified axis relative to another.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public final class PrismaticJoint extends PhysicsJoint {

    /**
     * X component of the sliding axis in local space.
     */
    private float axisX;

    /**
     * Y component of the sliding axis in local space.
     */
    private float axisY;

    /**
     * True if the translation limits are enabled.
     */
    private boolean enableLimit;

    /**
     * True if the motor is enabled to drive motion along the axis.
     */
    private boolean enableMotor;

    /**
     * Lower bound of the translation along the axis (world units).
     */
    private float lowerLimit;

    /**
     * Upper bound of the translation along the axis (world units).
     */
    private float upperLimit;

    /**
     * Maximum force the motor can apply along the axis (must be non-negative).
     */
    private float maxMotorForce;

    private PrismaticJoint() {
    }

    /**
     * Factory method to create a PrismaticJoint along a given axis.
     *
     * @param anchor the rigid body to constrain
     * @param axisX  X component of the sliding axis
     * @param axisY  Y component of the sliding axis
     * @return a new PrismaticJoint instance
     */
    public static PrismaticJoint createJoint(RigidBody anchor, float axisX, float axisY) {
        PrismaticJoint prismaticJoint = new PrismaticJoint();
        prismaticJoint.setRigidBodyB(anchor);
        prismaticJoint.axisX = axisX;
        prismaticJoint.axisY = axisY;

        return prismaticJoint;
    }

    /**
     * Creates the native LiquidFun prismatic joint in the physics World.
     *
     * @param world the physics World where the joint will be added
     */
    @Override
    public void create(World world) {
        Vec2 axis = new Vec2(axisX, axisY);

        PrismaticJointDef prismaticJointDef = new PrismaticJointDef();
        prismaticJointDef.initialize(getRigidBodyA().getBody(), getRigidBodyB().getBody(), getRigidBodyB().getBody().getWorldCenter(), axis);

        prismaticJointDef.setEnableLimit(enableLimit);
        if (enableLimit) {
            prismaticJointDef.setLowerTranslation(lowerLimit);
            prismaticJointDef.setUpperTranslation(upperLimit);
        }
        prismaticJointDef.setEnableMotor(enableMotor);
        if (enableMotor)
            prismaticJointDef.setMaxMotorForce(maxMotorForce);

        setNativeJoint(world.createJoint(prismaticJointDef));
        getNativeJoint().setUserData(this);

        prismaticJointDef.delete();
        axis.delete();
    }

    /**
     * Enables or disables translation limits for this joint.
     *
     * @param enableLimit true to enable limits, false to disable
     */
    public void setEnableLimit(boolean enableLimit) {
        this.enableLimit = enableLimit;
    }

    /**
     * Enables or disables the motor for this joint.
     *
     * @param enableMotor true to enable the motor, false to disable
     */
    public void setEnableMotor(boolean enableMotor) {
        this.enableMotor = enableMotor;
    }

    /**
     * Sets the lower translation limit (minimum slide distance).
     *
     * @param lowerLimit lower bound in world units
     */
    public void setLowerLimit(float lowerLimit) {
        this.lowerLimit = lowerLimit;
    }

    /**
     * Sets the upper translation limit (maximum slide distance).
     *
     * @param upperLimit upper bound in world units
     */
    public void setUpperLimit(float upperLimit) {
        this.upperLimit = upperLimit;
    }

    /**
     * Sets the maximum motor force. Must be non-negative.
     *
     * @param maxMotorForce maximum force applied by the motor
     */
    public void setMaxMotorForce(float maxMotorForce) {
        this.maxMotorForce = Math.max(0f, maxMotorForce);
    }
}
