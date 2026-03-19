package com.androidgames.antcolony.game.ant.fsm.states;

import com.androidgames.antcolony.engine.fsm.interfaces.Action;
import com.androidgames.antcolony.engine.fsm.interfaces.State;
import com.androidgames.antcolony.engine.fsm.interfaces.Transition;
import com.androidgames.antcolony.game.ant.fsm.actions.WanderAction;
import com.androidgames.antcolony.game.ant.fsm.transitions.WanderStateToSearchFoodState;

import java.util.Collections;
import java.util.List;

/**
 * State representing an ant wandering randomly in the environment.
 * <p>
 * During the update, the ant moves towards a randomly generated wander target.
 * No actions are performed on entry or exit. The main transition occurs
 * when the ant starts searching for food.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public class WanderState implements State {
    @Override
    public List<Action> onEntryActions() {
        return Collections.emptyList();
    }

    @Override
    public List<Action> onUpdateActions() {
        return List.of(new WanderAction());
    }

    @Override
    public List<Action> onExitActions() {
        return Collections.emptyList();
    }

    @Override
    public List<Transition> transitions() {
        return List.of(new WanderStateToSearchFoodState());
    }
}
