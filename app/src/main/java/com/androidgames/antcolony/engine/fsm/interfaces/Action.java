package com.androidgames.antcolony.engine.fsm.interfaces;

import com.androidgames.antcolony.engine.entities.GameObject;

/**
 * Represents a generic action that can be executed by a GameObject.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public interface Action {

    /**
     * Execute this action on the given GameObject.
     *
     * @param gameObject the actor performing the action
     * @param deltaTime  the time elapsed since the last frame update
     */
    void execute(GameObject gameObject, float deltaTime);
}
