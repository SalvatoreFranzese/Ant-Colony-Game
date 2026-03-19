package com.androidgames.antcolony.engine.components.inputs;

import com.badlogic.androidgames.framework.Input;

/**
 * Component for an interactive UI button.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public class UIButtonComponent extends TouchableComponent {

    /**
     * True if the button can be interacted with.
     */
    private boolean isTouchable;

    /**
     * Callback executed when the button is pressed (touch down inside bounds).
     */
    private Runnable onTouchDown;

    /**
     * Callback executed when the button is released (touch up).
     */
    private Runnable onTouchUp;

    /**
     * Handles touch down event.
     */
    @Override
    public void onTouchDown(Input.TouchEvent touchEvent) {
        super.onTouchDown(touchEvent);

        if (onTouchDown == null || !isTouchable) return;

        if (isInsideBounds(touchEvent.x, touchEvent.y))
            onTouchDown.run();
    }

    /**
     * Handles touch up event.
     */
    @Override
    public void onTouchUp(Input.TouchEvent touchEvent) {
        super.onTouchUp(touchEvent);

        if (onTouchUp == null) return;

        onTouchUp.run();
    }

    /**
     * Sets whether the button is currently touchable.
     *
     * @param isTouchable true to make the button touchable, false otherwise
     */
    public void setIsTouchable(boolean isTouchable) {
        this.isTouchable = isTouchable;
    }

    /**
     * Checks if the button is currently touchable.
     */
    public boolean isTouchable() {
        return isTouchable;
    }

    /**
     * Sets the callback to be executed when the button is pressed (touch down inside bounds).
     *
     * @param onTouchDown the Runnable to execute on touch down
     */
    public void setOnTouchDown(Runnable onTouchDown) {
        this.onTouchDown = onTouchDown;
    }

    /**
     * Sets the callback to be executed when the button is released (touch up).
     *
     * @param onTouchUp the Runnable to execute on touch up
     */
    public void setOnTouchUp(Runnable onTouchUp) {
        this.onTouchUp = onTouchUp;
    }

    @Override
    public void onRemove() {
        super.onRemove();

        isTouchable = false;
        onTouchDown = null;
        onTouchUp = null;
    }
}
