package com.androidgames.antcolony.engine.entities;

import com.androidgames.antcolony.engine.components.Component;
import com.androidgames.antcolony.engine.components.TransformComponent;
import com.androidgames.antcolony.engine.enums.ComponentType;

import java.util.EnumMap;

/**
 * Represents a game object in the game world.
 * A GameObject is composed of different components.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public class GameObject {

    /**
     * Map of components attached to this GameObject, indexed by their type.
     */
    private final EnumMap<ComponentType, Component> components = new EnumMap<>(ComponentType.class);

    /**
     * True if this object has been destroyed.
     */
    private boolean destroyed = false;

    /**
     * Each GameObject has a default TransformComponent (position and rotation).
     */
    private final TransformComponent transformComponent;

    /**
     * Creates a GameObject positioned at (0.0, 0.0) with no rotation.
     */
    public GameObject() {
        this.transformComponent = addComponent(TransformComponent.class);
    }

    /**
     * Creates a GameObject positioned at the given coordinates (x, y) with no rotation.
     *
     * @param x the x-coordinate of the GameObject
     * @param y the y-coordinate of the GameObject
     */
    public GameObject(float x, float y) {
        this.transformComponent = addComponent(TransformComponent.class);
        transformComponent.setX(x);
        transformComponent.setY(y);
        transformComponent.setAngle(0f);
    }

    /**
     * Creates a GameObject positioned at the given coordinates (x, y) with the specified rotation angle.
     *
     * @param x     the x-coordinate of the GameObject
     * @param y     the y-coordinate of the GameObject
     * @param angle the initial rotation angle of the GameObject (in degrees)
     */
    public GameObject(float x, float y, float angle) {
        this.transformComponent = addComponent(TransformComponent.class);
        transformComponent.setX(x);
        transformComponent.setY(y);
        transformComponent.setAngle(angle);
    }

    /**
     * Sets the position and rotation of the GameObject.
     *
     * @param x     the x-coordinate of the GameObject
     * @param y     the y-coordinate of the GameObject
     * @param angle the angle of the GameObject
     */
    public void setTransform(float x, float y, float angle) {
        transformComponent.setX(x);
        transformComponent.setY(y);
        transformComponent.setAngle(angle);
    }

    /**
     * Sets the rotation of the GameObject.
     *
     * @param angle the angle of the GameObject
     */
    public void setRotation(float angle) {
        transformComponent.setAngle(angle);
    }

    /**
     * Initializes all components.
     * Called when the GameObject is added to the scene.
     */
    public void initializeComponents() {
        for (Component component : components.values())
            component.onBeginPlay();
    }

    /**
     * Detaching all the components of the GameObject.
     */
    public void destroy() {
        removeAllComponents();
        destroyed = true;
    }

    /**
     * Returns true if this object has been destroyed.
     */
    public boolean isDestroyed() {
        return destroyed;
    }

    /**
     * Adds a component to this GameObject.
     *
     * @param componentClass the component to add
     * @return the created component
     */
    public <T extends Component> T addComponent(Class<T> componentClass) {
        try {
            T component = componentClass.getConstructor().newInstance();

            if (hasComponent(component.type()))
                throw new IllegalArgumentException("GameObject already contains a component of type: " + component.type());

            component.setOwner(this);
            components.put(component.type(), component);

            return component;
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Failed to create the component instance (" + componentClass + "). Make sure the class has a public no-argument constructor.", e);
        }
    }

    /**
     * Removes a component by type from this GameObject.
     *
     * @param type the type of the component to remove
     */
    public void removeComponent(ComponentType type) {
        Component removed = components.remove(type);
        if (removed != null)
            removed.onRemove();
    }

    /**
     * Removes all components from this GameObject.
     */
    public void removeAllComponents() {
        for (Component component : components.values())
            component.onRemove();

        components.clear();
    }

    /**
     * Returns the component of the specified type.
     *
     * @param type the type of the component to return
     */
    public Component getComponent(ComponentType type) {
        return components.get(type);
    }

    /**
     * Returns all attached components to this GameObject.
     */
    public Iterable<Component> getComponents() {
        return components.values();
    }

    /**
     * Checks if this GameObject has a component of the specified type.
     *
     * @param type the component type to check
     */
    public boolean hasComponent(ComponentType type) {
        return components.containsKey(type);
    }

    /**
     * Returns the x-coordinate of this GameObject
     */
    public float getX() {
        return transformComponent.getX();
    }

    /**
     * Returns the y-coordinate of this GameObject.
     */
    public float getY() {
        return transformComponent.getY();
    }

    /**
     * Returns the angle of this GameObject in degrees.
     */
    public float getAngle() {
        return transformComponent.getAngle();
    }
}
