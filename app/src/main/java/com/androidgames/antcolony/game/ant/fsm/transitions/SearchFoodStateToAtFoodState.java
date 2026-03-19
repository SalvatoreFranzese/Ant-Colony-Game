package com.androidgames.antcolony.game.ant.fsm.transitions;

import com.androidgames.antcolony.engine.fsm.interfaces.Action;
import com.androidgames.antcolony.engine.fsm.interfaces.Condition;
import com.androidgames.antcolony.engine.fsm.interfaces.State;
import com.androidgames.antcolony.engine.fsm.interfaces.Transition;
import com.androidgames.antcolony.game.ant.fsm.conditions.AtFoodCondition;
import com.androidgames.antcolony.game.ant.fsm.states.AtFoodState;

import java.util.Collections;
import java.util.List;

/**
 * Transition from SearchFoodState to AtFoodState.
 * <p>
 * This transition occurs when the ant reaches a food target.
 * No additional actions are performed during the transition.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public class SearchFoodStateToAtFoodState implements Transition {
    @Override
    public Condition condition() {
        return new AtFoodCondition();
    }

    @Override
    public List<Action> actions() {
        return Collections.emptyList();
    }

    @Override
    public State targetState() {
        return new AtFoodState();
    }
}