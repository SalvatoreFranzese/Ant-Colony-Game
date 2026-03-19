package com.androidgames.antcolony.engine.components.physics;

import com.androidgames.antcolony.engine.components.Component;
import com.androidgames.antcolony.engine.enums.ComponentType;
import com.badlogic.androidgames.framework.Graphics;
import com.google.fpl.liquidfun.World;

/**
 * Base class for all physics components.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public abstract class PhysicsComponent extends Component {

    /**
     * Every component related to physics needs to reference World in order for the simulation to proceed.
     */
    private World world;

    @Override
    public ComponentType type() {
        return ComponentType.PHYSICS;
    }

    /**
     * Updates the physics state of this component.
     *
     * @param deltaTime time elapsed since the last update
     */
    public void update(float deltaTime) {
    }

    /**
     * Return the physics world associated with this component.
     */
    public World getWorld() {
        return world;
    }

    /**
     * Sets the physics world for this component.
     */
    public void setWorld(World world) {
        this.world = world;
    }

    /**
     * Draws debug colliders associated with this component.
     */
    public void drawDebugColliders(Graphics graphics) {
    }
}
