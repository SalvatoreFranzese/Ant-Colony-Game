package com.androidgames.antcolony.game.ant.fsm.states;

import com.androidgames.antcolony.engine.fsm.interfaces.Action;
import com.androidgames.antcolony.engine.fsm.interfaces.State;
import com.androidgames.antcolony.engine.fsm.interfaces.Transition;
import com.androidgames.antcolony.game.ant.fsm.actions.DropFoodAction;
import com.androidgames.antcolony.game.ant.fsm.actions.MoveToNestAction;
import com.androidgames.antcolony.game.ant.fsm.transitions.ReturnToNestStateToWanderState;

import java.util.Collections;
import java.util.List;

/**
 * State representing an ant carrying food and returning to the nest.
 * <p>
 * During the update, the ant moves towards the nest. Upon exiting
 * this state, the ant drops the carried food. The main transition
 * is back to the wandering state after delivering the food.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public class ReturnToNestState implements State {
    @Override
    public List<Action> onEntryActions() {
        return Collections.emptyList();
    }

    @Override
    public List<Action> onUpdateActions() {
        return List.of(new MoveToNestAction());
    }

    @Override
    public List<Action> onExitActions() {
        return List.of(new DropFoodAction());
    }

    @Override
    public List<Transition> transitions() {
        return List.of(new ReturnToNestStateToWanderState());
    }
}
