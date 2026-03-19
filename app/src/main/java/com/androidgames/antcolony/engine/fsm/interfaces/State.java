package com.androidgames.antcolony.engine.fsm.interfaces;

import java.util.List;

/**
 * Represents a state in a finite state machine.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public interface State {

    /**
     * Actions to perform when entering the state.
     */
    List<Action> onEntryActions();

    /**
     * Actions to perform while this state is active.
     * Called every frame of the FSM.
     */
    List<Action> onUpdateActions();

    /**
     * Actions to perform when exiting this state.
     */
    List<Action> onExitActions();

    /**
     * All outgoing transitions from this state.
     */
    List<Transition> transitions();
}
