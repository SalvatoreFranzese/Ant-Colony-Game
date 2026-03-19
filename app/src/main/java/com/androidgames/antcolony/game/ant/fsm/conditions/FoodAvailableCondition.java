package com.androidgames.antcolony.game.ant.fsm.conditions;

import com.androidgames.antcolony.engine.entities.GameObject;
import com.androidgames.antcolony.engine.enums.ComponentType;
import com.androidgames.antcolony.engine.fsm.interfaces.Condition;
import com.androidgames.antcolony.game.GameManager;
import com.androidgames.antcolony.game.ant.components.AntMemoryComponent;

/**
 * Condition that checks whether there is at least one unclaimed food available in the game.
 * <p>
 * This condition evaluates to true if there exists at least one food object that has not been claimed
 * by any ant, or if the actor ant itself has already claimed a food target.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public class FoodAvailableCondition implements Condition {
    @Override
    public boolean evaluate(GameObject actor, GameObject target) {
        AntMemoryComponent memory = (AntMemoryComponent) actor.getComponent(ComponentType.DATA);
        if (memory == null) return false;

        // If the ant already has a target, consider food available if it owns that target
        if (memory.getTarget() != null) {
            GameObject claimingAnt = GameManager.getInstance().getClaimingAnt(memory.getTarget());
            if (claimingAnt == actor)
                return true; // Food is claimed by this ant -> available

            // Otherwise, reset the target as it's claimed by another ant
            memory.setTarget(null);
        }

        // Check all available food items
        for (GameObject food : GameManager.getInstance().getAvailableFoods()) {
            if (!food.isDestroyed()) {
                GameObject claimingAnt = GameManager.getInstance().getClaimingAnt(food);

                // Food is available if unclaimed or claimed by this ant
                if (claimingAnt == null || claimingAnt == actor) {
                    return true;
                }
            }
        }

        // No available food found
        return false;
    }
}
