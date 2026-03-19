package com.androidgames.antcolony.engine.components;

import com.androidgames.antcolony.engine.entities.GameObject;
import com.androidgames.antcolony.engine.enums.ComponentType;

/**
 * Base class for components that can be attached to a GameObject.
 * Each component has a type and can be attached to or detached from an GameObject.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public abstract class Component {

    /**
     * The GameObject that owns this component.
     */
    private GameObject owner;

    /**
     * Returns the type of this component.
     */
    public abstract ComponentType type();

    /**
     * Called when the component is being added to the scene.
     */
    public void onBeginPlay() {
    }

    /**
     * Returns the GameObject that owns this component.
     */
    public GameObject getOwner() {
        return owner;
    }

    /**
     * Sets the owner of this component.
     *
     * @param owner the GameObject that owns this component
     */
    public void setOwner(GameObject owner) {
        this.owner = owner;
    }

    /**
     * Called when the component is removed.
     */
    public void onRemove() {
        this.owner = null;
    }
}
