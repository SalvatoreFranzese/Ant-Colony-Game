package com.androidgames.antcolony.game.ant.fsm.states;

import com.androidgames.antcolony.engine.fsm.interfaces.Action;
import com.androidgames.antcolony.engine.fsm.interfaces.State;
import com.androidgames.antcolony.engine.fsm.interfaces.Transition;
import com.androidgames.antcolony.game.ant.fsm.actions.GrabFoodAction;
import com.androidgames.antcolony.game.ant.fsm.transitions.AtFoodStateToReturnToNestState;

import java.util.Collections;
import java.util.List;

/**
 * State representing an ant that has reached a food source.
 * <p>
 * On entry, the ant grabs the food. No actions are performed during
 * update or exit. Transitions to returning-to-nest state are defined.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public class AtFoodState implements State {
    @Override
    public List<Action> onEntryActions() {
        return List.of(new GrabFoodAction());
    }

    @Override
    public List<Action> onUpdateActions() {
        return Collections.emptyList();
    }

    @Override
    public List<Action> onExitActions() {
        return Collections.emptyList();
    }

    @Override
    public List<Transition> transitions() {
        return List.of(new AtFoodStateToReturnToNestState());
    }
}
