package com.androidgames.antcolony.engine.enums;

/**
 * Defines the physical behaviour of a body in the physics system.
 *
 * @author Salvatore Franzese
 */
public enum BodyType {

    /**
     * Does not move and is not affected by forces.
     */
    STATIC,

    /**
     * Moves and is affected by forces and collisions.
     */
    DYNAMIC,

    /**
     * Moves but is not affected by forces.
     */
    KINEMATIC
}
