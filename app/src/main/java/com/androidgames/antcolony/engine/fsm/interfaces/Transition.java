package com.androidgames.antcolony.engine.fsm.interfaces;

import java.util.List;

/**
 * Represents a transition between two states in a finite state machine.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public interface Transition {

    /**
     * Transition activation condition.
     */
    Condition condition();

    /**
     * Actions to be performed immediately when the transition is triggered.
     */
    List<Action> actions();

    /**
     * Destination State of this transition.
     */
    State targetState();
}
