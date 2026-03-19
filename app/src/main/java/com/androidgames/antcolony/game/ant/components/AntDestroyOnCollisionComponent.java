package com.androidgames.antcolony.game.ant.components;

import com.androidgames.antcolony.engine.components.behaviours.DestroyOnCollisionBehaviourComponent;
import com.androidgames.antcolony.engine.components.physics.RigidBody;
import com.androidgames.antcolony.engine.entities.GameObject;
import com.androidgames.antcolony.engine.enums.ComponentType;
import com.androidgames.antcolony.game.GameManager;

/**
 * Behaviour component that handles the destruction of an ant when a collision occurs.
 * It manages food release/unclaiming and removes the ant from the current level.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public final class AntDestroyOnCollisionComponent extends DestroyOnCollisionBehaviourComponent {
    @Override
    public void onBeginOverlap(RigidBody other) {
        if (other == null || other.getOwner() == null) return;

        AntMemoryComponent antMemory = (AntMemoryComponent) other.getOwner().getComponent(ComponentType.DATA);
        if (antMemory == null) return;

        // If the ant is carrying food, destroy it
        if (antMemory.isCarryingFood()) {
            GameObject food = antMemory.getCarriedFood();
            GameManager.getInstance().releaseFood(food);
            food.destroy();
        } else {
            // If the ant has a target, re-register it as available
            // and remove it from the list of claimed food
            GameObject target = antMemory.getTarget();

            GameManager.getInstance().unclaimFood(target);
        }

        // Remove the ant from the current game level
        GameManager.getInstance().getCurrentLevel().removeAnt(other.getOwner());

        GameManager.getInstance().decreaseTime(GameManager.getInstance().getTimePenaltyPerAntDestroyed());

        super.onBeginOverlap(other);

        GameManager.getInstance().getCurrentLevel().playAntDeathSound();
    }
}
