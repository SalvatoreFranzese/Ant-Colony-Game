package com.androidgames.antcolony.game.ant.fsm.states;

import com.androidgames.antcolony.engine.fsm.interfaces.Action;
import com.androidgames.antcolony.engine.fsm.interfaces.State;
import com.androidgames.antcolony.engine.fsm.interfaces.Transition;
import com.androidgames.antcolony.game.ant.fsm.actions.MoveToFoodAction;
import com.androidgames.antcolony.game.ant.fsm.transitions.SearchFoodStateToAtFoodState;
import com.androidgames.antcolony.game.ant.fsm.transitions.SearchFoodStateToWanderState;

import java.util.Collections;
import java.util.List;

/**
 * State representing an ant actively searching for food.
 * <p>
 * During the update, the ant moves towards a food target. No actions
 * are performed on entry or exit. Transitions occur when the ant reaches
 * food or when no food is available, returning to wandering.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public class SearchFoodState implements State {
    @Override
    public List<Action> onEntryActions() {
        return Collections.emptyList();
    }

    @Override
    public List<Action> onUpdateActions() {
        return List.of(new MoveToFoodAction());
    }

    @Override
    public List<Action> onExitActions() {
        return Collections.emptyList();
    }

    @Override
    public List<Transition> transitions() {
        return List.of(
                new SearchFoodStateToAtFoodState(),
                new SearchFoodStateToWanderState()
        );
    }
}
