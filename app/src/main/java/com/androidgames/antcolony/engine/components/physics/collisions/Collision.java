package com.androidgames.antcolony.engine.components.physics.collisions;

import com.androidgames.antcolony.engine.components.physics.RigidBody;

/**
 * Represents a collision between two RigidBody objects.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public class Collision {

    /**
     * The first rigid body involved in the collision.
     */
    private RigidBody a;

    /**
     * The second rigid body involved in the collision.
     */
    private RigidBody b;

    public Collision() {
    }

    /**
     * Creates a collision between two rigid bodies.
     *
     * @param a the first rigid body
     * @param b the second rigid body
     * @throws IllegalArgumentException if either rigid body is null
     */
    public Collision(RigidBody a, RigidBody b) {
        if (a == null || b == null)
            throw new IllegalArgumentException("GameObjects in a collision cannot be null");

        this.a = a;
        this.b = b;
    }

    /**
     * Two collisions are considered equal regardless of the order of the bodies (i.e.,
     * collision between A and B is equal to collision between B and A).
     *
     * @param other the object to compare
     * @return true if the collisions involve the same rigid bodies
     */
    @Override
    public boolean equals(Object other) {
        if (this == other)
            return true;

        if (!(other instanceof Collision))
            return false;

        Collision otherCollision = (Collision) other;
        return (a.equals(otherCollision.a) && b.equals(otherCollision.b)) ||
                (a.equals(otherCollision.b) && b.equals(otherCollision.a));
    }

    @Override
    public int hashCode() {
        return a.hashCode() ^ b.hashCode();
    }

    /**
     * Returns the first rigid body in the collision.
     */
    public RigidBody getA() {
        return a;
    }

    /**
     * Sets the first rigid body in the collision.
     *
     * @param a rigid body A
     */
    public void setA(RigidBody a) {
        this.a = a;
    }

    /**
     * Returns the second rigid body in the collision.
     *
     * @return rigid body B
     */
    public RigidBody getB() {
        return b;
    }

    /**
     * Sets the second rigid body in the collision.
     *
     * @param b rigid body B
     */
    public void setB(RigidBody b) {
        this.b = b;
    }
}
