package com.androidgames.antcolony.engine.components.physics.joints;

import com.google.fpl.liquidfun.MouseJointDef;
import com.google.fpl.liquidfun.World;

/**
 * A mouse joint allows dragging a RigidBody to a target point in the world.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public final class MouseJoint extends PhysicsJoint {

    private MouseJoint() {
    }

    /**
     * Creates the native LiquidFun mouse joint in the physics World.
     *
     * @param world the physics World where the joint will be added
     */
    @Override
    public void create(World world) {
        setRigidBodyB(getRigidBodyA());

        MouseJointDef mouseJointDef = new MouseJointDef();
        mouseJointDef.setBodyA(getRigidBodyA().getBody());
        mouseJointDef.setBodyB(getRigidBodyB().getBody());
        mouseJointDef.setTarget(getRigidBodyA().getBodyPositionX(), getRigidBodyA().getBodyPositionY());

        setNativeJoint(world.createJoint(mouseJointDef));

        mouseJointDef.delete();
    }
}
