package com.androidgames.antcolony.game.ant.fsm.transitions;

import com.androidgames.antcolony.engine.fsm.interfaces.Action;
import com.androidgames.antcolony.engine.fsm.interfaces.Condition;
import com.androidgames.antcolony.engine.fsm.interfaces.State;
import com.androidgames.antcolony.engine.fsm.interfaces.Transition;
import com.androidgames.antcolony.game.ant.fsm.conditions.NoFoodAvailableCondition;
import com.androidgames.antcolony.game.ant.fsm.states.WanderState;

import java.util.Collections;
import java.util.List;

/**
 * Transition from SearchFoodState to WanderState.
 * <p>
 * This transition occurs when no unclaimed food is available in the game.
 * No additional actions are performed during the transition.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public class SearchFoodStateToWanderState implements Transition {
    @Override
    public Condition condition() {
        return new NoFoodAvailableCondition();
    }

    @Override
    public List<Action> actions() {
        return Collections.emptyList();
    }

    @Override
    public State targetState() {
        return new WanderState();
    }
}
