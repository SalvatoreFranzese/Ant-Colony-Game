package com.androidgames.antcolony.engine.components.physics.collisions;

import com.androidgames.antcolony.engine.components.physics.RigidBody;
import com.badlogic.androidgames.framework.Pool;
import com.google.fpl.liquidfun.Body;
import com.google.fpl.liquidfun.Contact;
import com.google.fpl.liquidfun.ContactListener;
import com.google.fpl.liquidfun.Fixture;

import java.util.HashSet;
import java.util.function.Consumer;

/**
 * Detect collisions between fixtures in the simulation world.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public class ContactManager extends ContactListener {

    /**
     * Pool used to recycle Collision objects to minimize allocations.
     */
    private final Pool<Collision> collisionPool;

    /**
     * Buffer containing collisions that started in the current physics step.
     */
    private final HashSet<Collision> collisionBeginEvents = new HashSet<>();

    /**
     * Buffer containing collisions that ended in the current physics step.
     */
    private final HashSet<Collision> collisionEndEvents = new HashSet<>();

    public ContactManager() {
        this(16);
    }

    public ContactManager(int maxSize) {
        collisionPool = new Pool<>(Collision::new, maxSize);
    }

    /**
     * Executes an action for each collision that began in the current step,
     * then clears the buffer and releases the objects to the pool.
     *
     * @param action consumer function to apply on each collision
     */
    public void forEachBeginCollision(Consumer<Collision> action) {
        for (Collision collision : collisionBeginEvents) {
            action.accept(collision);
            collisionPool.release(collision);
        }

        collisionBeginEvents.clear();
    }

    /**
     * Executes an action for each collision that ended in the current step,
     * then clears the buffer and releases the objects to the pool.
     *
     * @param action consumer function to apply on each collision
     */
    public void forEachEndCollision(Consumer<Collision> action) {
        for (Collision collision : collisionEndEvents) {
            action.accept(collision);
            collisionPool.release(collision);
        }

        collisionEndEvents.clear();
    }

    /**
     * Called when two fixtures start to collide.
     * The event is registered into the begin-collision buffer (collisionBeginEvents).
     *
     * @param contact the Box2D contact object describing the collision
     */
    @Override
    public void beginContact(Contact contact) {
        super.beginContact(contact);
        registerContact(contact, collisionBeginEvents);
    }

    /**
     * Called when two fixtures end to collide.
     * The event is registered into the end-collision buffer (collisionEndEvents).
     *
     * @param contact the Box2D contact object describing the collision
     */
    @Override
    public void endContact(Contact contact) {
        super.endContact(contact);
        registerContact(contact, collisionEndEvents);
    }

    /**
     * Extracts the RigidBody objects from a Contact and stores a Collision in the given buffer.
     *
     * @param contact the collision contact
     * @param buffer  the target buffer
     */
    private void registerContact(Contact contact, HashSet<Collision> buffer) {
        // Extracts the Fixtures involved in the collision
        Fixture fixtureA = contact.getFixtureA();
        Fixture fixtureB = contact.getFixtureB();

        // Retrieve the physical bodies of each fixture
        Body bodyA = fixtureA.getBody();
        Body bodyB = fixtureB.getBody();

        // We get the corresponding RigidBody
        RigidBody rigidBodyA = (RigidBody) bodyA.getUserData();
        RigidBody rigidBodyB = (RigidBody) bodyB.getUserData();

        // Recycle Collision objects to minimize allocations
        Collision collision = collisionPool.acquire();
        collision.setA(rigidBodyA);
        collision.setB(rigidBodyB);

        // Save the collision which will be handled later
        buffer.add(collision);
    }
}
