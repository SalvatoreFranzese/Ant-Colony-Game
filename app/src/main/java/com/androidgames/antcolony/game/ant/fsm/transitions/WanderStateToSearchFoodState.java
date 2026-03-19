package com.androidgames.antcolony.game.ant.fsm.transitions;

import com.androidgames.antcolony.engine.fsm.interfaces.Action;
import com.androidgames.antcolony.engine.fsm.interfaces.Condition;
import com.androidgames.antcolony.engine.fsm.interfaces.State;
import com.androidgames.antcolony.engine.fsm.interfaces.Transition;
import com.androidgames.antcolony.game.ant.fsm.conditions.FoodAvailableCondition;
import com.androidgames.antcolony.game.ant.fsm.states.SearchFoodState;

import java.util.Collections;
import java.util.List;

/**
 * Transition from WanderState to SearchFoodState.
 * <p>
 * This transition occurs when there is at least one unclaimed food available in the game.
 * No additional actions are performed during the transition.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public class WanderStateToSearchFoodState implements Transition {
    @Override
    public Condition condition() {
        return new FoodAvailableCondition();
    }

    @Override
    public List<Action> actions() {
        return Collections.emptyList();
    }

    @Override
    public State targetState() {
        return new SearchFoodState();
    }
}
