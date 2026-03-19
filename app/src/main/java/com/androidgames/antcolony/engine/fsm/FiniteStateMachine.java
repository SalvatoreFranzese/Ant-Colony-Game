package com.androidgames.antcolony.engine.fsm;

import com.androidgames.antcolony.engine.entities.GameObject;
import com.androidgames.antcolony.engine.fsm.interfaces.Action;
import com.androidgames.antcolony.engine.fsm.interfaces.State;
import com.androidgames.antcolony.engine.fsm.interfaces.Transition;

import java.util.ArrayList;
import java.util.List;

/**
 * A simple finite state machine (FSM) implementation for a single GameObject.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public final class FiniteStateMachine {

    /**
     * The GameObject that owns this FSM.
     */
    private final GameObject owner;

    /**
     * Temporary list to store actions for each step.
     */
    private final List<Action> actions = new ArrayList<>(4);

    /**
     * The current active state of the FSM.
     */
    private State currentState;

    public FiniteStateMachine(GameObject owner, State initialState) {
        this.owner = owner;
        this.currentState = initialState;
    }

    /**
     * Perform a single step of the FSM.
     * Evaluates outgoing transitions and executes the appropriate actions.
     */
    public List<Action> stepAndGetActions(GameObject currentTarget) {
        actions.clear();

        // Iterate through all outgoing transitions from the current state
        for (Transition transition : currentState.transitions()) {

            //Iterate on all targets
            if (transition.condition().evaluate(owner, currentTarget)) {

                // Before changing state, execute all exit actions of the current state
                actions.addAll(currentState.onExitActions());

                // Execute all actions associated with the transition itself
                actions.addAll(transition.actions());

                // Move to the target state
                currentState = transition.targetState();

                // Execute all entry actions of the new state
                actions.addAll(currentState.onEntryActions());

                return actions;
            }
        }

        // If no transition was triggered, perform the current state update actions
        actions.addAll(currentState.onUpdateActions());
        return actions;
    }
}
