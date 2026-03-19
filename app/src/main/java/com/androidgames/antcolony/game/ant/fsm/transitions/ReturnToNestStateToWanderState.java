package com.androidgames.antcolony.game.ant.fsm.transitions;

import com.androidgames.antcolony.engine.fsm.interfaces.Action;
import com.androidgames.antcolony.engine.fsm.interfaces.Condition;
import com.androidgames.antcolony.engine.fsm.interfaces.State;
import com.androidgames.antcolony.engine.fsm.interfaces.Transition;
import com.androidgames.antcolony.game.ant.fsm.conditions.AtNestCondition;
import com.androidgames.antcolony.game.ant.fsm.states.WanderState;

import java.util.Collections;
import java.util.List;

/**
 * Transition from ReturnToNestState to WanderState.
 * <p>
 * This transition occurs when the ant has reached the nest.
 * No additional actions are performed during the transition.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public class ReturnToNestStateToWanderState implements Transition {
    @Override
    public Condition condition() {
        return new AtNestCondition();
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