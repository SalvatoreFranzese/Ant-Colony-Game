package com.androidgames.antcolony.engine.fsm.interfaces;

import com.androidgames.antcolony.engine.entities.GameObject;

/**
 * Represents a boolean condition evaluated between two GameObjects.
 * Used as the guard for a transition in a finite state machine.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public interface Condition {

    /**
     * Evaluate the condition for the given actor and target.
     *
     * @param actor  the GameObject performing the evaluation
     * @param target the GameObject considered as the target
     */
    boolean evaluate(GameObject actor, GameObject target);
}
