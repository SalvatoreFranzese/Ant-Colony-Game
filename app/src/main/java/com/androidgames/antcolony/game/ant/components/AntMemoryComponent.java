package com.androidgames.antcolony.game.ant.components;

import com.androidgames.antcolony.engine.components.Component;
import com.androidgames.antcolony.engine.entities.GameObject;
import com.androidgames.antcolony.engine.enums.ComponentType;

/**
 * Internal memory of an ant for behaviour management.
 * <p>
 * This component keeps track of:
 * <ul>
 *     <li>The food currently carried by the ant</li>
 *     <li>The current target the ant is moving towards (food or nest)</li>
 *     <li>The random wander target when the ant is in wander state</li>
 * </ul>
 * <p>
 * The data is used by the ant's FSM (Finite State Machine) to drive decisions.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public final class AntMemoryComponent extends Component {

    /**
     * The food currently carried by the ant.
     */
    private GameObject carriedFood;

    /**
     * The current target the ant is moving towards (food or nest)
     */
    private GameObject target;

    /**
     * The random target for wandering when the ant is in wander state
     */
    private GameObject wanderTarget;

    public AntMemoryComponent() {
    }

    @Override
    public ComponentType type() {
        return ComponentType.DATA;
    }

    /**
     * Stores the food currently carried by the ant.
     *
     * @param food the food GameObject to pick up
     */
    public void pickUpFood(GameObject food) {
        if (food == null) return;
        this.carriedFood = food;
    }

    /**
     * Returns the food currently carried by the ant.
     */
    public GameObject getCarriedFood() {
        return carriedFood;
    }

    /**
     * Drops the currently carried food.
     *
     * @return the dropped food GameObject, or null if none
     */
    public GameObject dropFood() {
        GameObject tmp = carriedFood;
        carriedFood = null;
        return tmp;
    }

    /**
     * Checks whether the ant is currently carrying food.
     *
     * @return true if the ant is carrying food
     */
    public boolean isCarryingFood() {
        return carriedFood != null;
    }

    /**
     * Returns the current target the ant is moving towards.
     */
    public GameObject getTarget() {
        return target;
    }

    /**
     * Sets the target the ant should move towards.
     *
     * @param target the target to follow
     */
    public void setTarget(GameObject target) {
        this.target = target;
    }

    /**
     * Returns the wander target used during wander movement.
     *
     * @return the wander target GameObject, or null if not set
     */
    public GameObject getWanderTarget() {
        return wanderTarget;
    }

    /**
     * Sets the wander target used during wander movement.
     *
     * @param wanderTarget the GameObject to reach while wandering
     */
    public void setWanderTarget(GameObject wanderTarget) {
        this.wanderTarget = wanderTarget;
    }
}
