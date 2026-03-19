package com.androidgames.antcolony.game.ant.fsm.conditions;

import com.androidgames.antcolony.engine.entities.GameObject;
import com.androidgames.antcolony.engine.enums.ComponentType;
import com.androidgames.antcolony.engine.fsm.interfaces.Condition;
import com.androidgames.antcolony.game.ant.components.AntMemoryComponent;

/**
 * Condition that checks whether an ant is currently carrying food.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public class CarryingFoodCondition implements Condition {
    @Override
    public boolean evaluate(GameObject actor, GameObject target) {
        AntMemoryComponent antMemory = (AntMemoryComponent) actor.getComponent(ComponentType.DATA);
        return antMemory != null && antMemory.isCarryingFood();
    }
}
