package com.androidgames.antcolony.engine.components.inputs;

import com.androidgames.antcolony.engine.components.Component;
import com.androidgames.antcolony.engine.enums.ComponentType;
import com.badlogic.androidgames.framework.Input;

/**
 * Base component responsible for handling input events.
 * All components that react to user interaction should extend this class.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public abstract class InputComponent extends Component {

    @Override
    public ComponentType type() {
        return ComponentType.INPUT;
    }

    /**
     * Processes a touch event.
     *
     * @param touchEvent the input touch event to process
     */
    public abstract void process(Input.TouchEvent touchEvent);
}
