package com.androidgames.antcolony.engine.components.animations;

import com.androidgames.antcolony.engine.components.Component;
import com.androidgames.antcolony.engine.enums.ComponentType;

/**
 * Base class for all animation components.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public abstract class AnimationComponent extends Component {

    @Override
    public ComponentType type() {
        return ComponentType.ANIMATION;
    }

    /**
     * Updates the animation state.
     *
     * @param deltaTime time elapsed since last update (in seconds)
     */
    public abstract void update(float deltaTime);

    /**
     * Starts or resumes the animation.
     */
    public abstract void play();

    /**
     * Stops the animation.
     */
    public abstract void stop();

    /**
     * Returns true if the animation has finished.
     */
    public abstract boolean isFinished();
}
