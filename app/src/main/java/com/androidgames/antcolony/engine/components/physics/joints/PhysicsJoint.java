package com.androidgames.antcolony.engine.components.physics.joints;

import com.androidgames.antcolony.engine.components.physics.RigidBody;
import com.google.fpl.liquidfun.Joint;
import com.google.fpl.liquidfun.World;

/**
 * Base class representing a joint between two rigid bodies in the physics world.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public abstract class PhysicsJoint {

    /**
     * The first rigid body connected by the joint.
     */
    private RigidBody rigidBodyA;

    /**
     * The second rigid body connected by the joint.
     */
    private RigidBody rigidBodyB;

    /**
     * The native LiquidFun joint instance.
     */
    private Joint nativeJoint;

    protected PhysicsJoint() {
    }

    /**
     * Creates the joint.
     * Concrete subclasses must implement this to define the specific joint type and properties.
     *
     * @param world the physics world where the joint will be created
     */
    public abstract void create(World world);

    /**
     * Returns the first rigid body connected by the joint.
     *
     * @return rigid body A
     */
    public RigidBody getRigidBodyA() {
        return rigidBodyA;
    }

    /**
     * Sets the first rigid body connected by the joint.
     *
     * @param rigidBodyA rigid body A
     */
    public void setRigidBodyA(RigidBody rigidBodyA) {
        this.rigidBodyA = rigidBodyA;
    }

    /**
     * Returns the second rigid body connected by the joint.
     *
     * @return rigid body B
     */
    public RigidBody getRigidBodyB() {
        return rigidBodyB;
    }

    /**
     * Sets the second rigid body connected by the joint.
     *
     * @param rigidBodyB rigid body B
     */
    public void setRigidBodyB(RigidBody rigidBodyB) {
        this.rigidBodyB = rigidBodyB;
    }

    /**
     * Returns the native LiquidFun joint.
     *
     * @return the native {@link Joint} instance
     */
    public Joint getNativeJoint() {
        return nativeJoint;
    }

    /**
     * Sets the native LiquidFun joint.
     *
     * @param nativeJoint the native Joint instance
     */
    public void setNativeJoint(Joint nativeJoint) {
        this.nativeJoint = nativeJoint;
    }
}
