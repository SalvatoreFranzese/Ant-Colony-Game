package com.androidgames.antcolony.game.ant.fsm.conditions;

import com.androidgames.antcolony.engine.entities.GameObject;
import com.androidgames.antcolony.engine.fsm.interfaces.Condition;
import com.androidgames.antcolony.engine.utils.Perception;

/**
 * Condition that checks whether an ant has reached the nest.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public class AtNestCondition implements Condition {
    @Override
    public boolean evaluate(GameObject actor, GameObject target) {
        if (target == null) return false;
        return Perception.isAtPosition(actor, target, 25.f);
    }
}
