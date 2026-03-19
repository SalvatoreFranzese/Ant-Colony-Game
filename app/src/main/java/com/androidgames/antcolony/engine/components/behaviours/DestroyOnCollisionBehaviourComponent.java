package com.androidgames.antcolony.engine.components.behaviours;

import com.androidgames.antcolony.engine.components.physics.RigidBody;

/**
 * Behaviour component that destroys the other GameObject on collision.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public class DestroyOnCollisionBehaviourComponent extends BehaviourComponent {

    /**
     * Called when this entity begins overlapping another rigid body.
     * Destroys the owner of the other rigid body.
     *
     * @param other the other RigidBody involved in the collision
     */
    @Override
    public void onBeginOverlap(RigidBody other) {
        if (other != null && other.getOwner() != null)
            other.getOwner().destroy();
    }
}
