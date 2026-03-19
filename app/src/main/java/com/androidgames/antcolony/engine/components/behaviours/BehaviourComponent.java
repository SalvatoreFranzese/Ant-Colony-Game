package com.androidgames.antcolony.engine.components.behaviours;

import com.androidgames.antcolony.engine.components.Component;
import com.androidgames.antcolony.engine.components.physics.RigidBody;
import com.androidgames.antcolony.engine.enums.ComponentType;

/**
 * Component that handles GameObject behaviour logic.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public abstract class BehaviourComponent extends Component {

    @Override
    public ComponentType type() {
        return ComponentType.BEHAVIOR;
    }

    /**
     * Called each frame.
     *
     * @param deltaTime time elapsed since last frame (seconds)
     */
    public void update(float deltaTime) {
    }

    /**
     * Called when this rigid body begins overlapping with another.
     *
     * @param other the other RigidBody involved in the overlap
     */
    public abstract void onBeginOverlap(RigidBody other);

    /**
     * Called when this rigid body stops overlapping with another.
     *
     * @param other the other RigidBody involved in the overlap
     */
    public void onEndOverlap(RigidBody other) {
    }
}
