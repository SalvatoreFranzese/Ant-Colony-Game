package com.androidgames.antcolony.game.ant.fsm.conditions;

import com.androidgames.antcolony.engine.entities.GameObject;
import com.androidgames.antcolony.engine.fsm.interfaces.Condition;
import com.androidgames.antcolony.engine.utils.Perception;

/**
 * Condition that checks whether an ant is close enough to a food target.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public class AtFoodCondition implements Condition {
    @Override
    public boolean evaluate(GameObject actor, GameObject target) {
        if (target == null) return false;
        return Perception.canSee(actor, target, 20.f);
    }
}
