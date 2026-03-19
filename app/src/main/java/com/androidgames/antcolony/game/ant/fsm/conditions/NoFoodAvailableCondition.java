package com.androidgames.antcolony.game.ant.fsm.conditions;

import com.androidgames.antcolony.engine.entities.GameObject;
import com.androidgames.antcolony.engine.fsm.interfaces.Condition;
import com.androidgames.antcolony.game.GameManager;

/**
 * Condition that checks whether there is no unclaimed food left in the game.
 * <p>
 * Evaluates to true if all food objects have been claimed by ants.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public class NoFoodAvailableCondition implements Condition {
    @Override
    public boolean evaluate(GameObject actor, GameObject target) {
        for (GameObject food : GameManager.getInstance().getAvailableFoods()) {
            if (!GameManager.getInstance().isFoodClaimed(food)) {
                return false; // There is at least one free food
            }
        }

        return true; // All claimed
    }
}
