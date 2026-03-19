package com.androidgames.antcolony.engine.components.inputs;

import com.badlogic.androidgames.framework.Input;

/**
 * The base input component that handles touch events.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public abstract class TouchableComponent extends InputComponent {

    /**
     * The x-coordinate of top-left corner of the clickable area.
     */
    private float boundX;

    /**
     * The y-coordinate of the top-left corner of the clickable area.
     */
    private float boundY;

    /**
     * The width of the clickable area of button.
     */
    private float boundWidth;

    /**
     * The height of the clickable area of button.
     */
    private float boundHeight;

    /**
     * Processes a touch event and calls the corresponding handler.
     *
     * @param touchEvent the touch input event
     */
    @Override
    public void process(Input.TouchEvent touchEvent) {
        switch (touchEvent.type) {
            case Input.TouchEvent.TOUCH_DOWN:
                onTouchDown(touchEvent);
                break;
            case Input.TouchEvent.TOUCH_UP:
                onTouchUp(touchEvent);
                break;
            case Input.TouchEvent.TOUCH_DRAGGED:
                onTouchDragged(touchEvent);
                break;
            default:
                break;
        }
    }

    /**
     * Called when a touch down event occurs.
     *
     * @param touchEvent the touch input event
     */
    public void onTouchDown(Input.TouchEvent touchEvent) {
    }

    /**
     * Called when a touch up event occurs.
     *
     * @param touchEvent the touch input event
     */
    public void onTouchUp(Input.TouchEvent touchEvent) {
    }

    /**
     * Called when a touch dragged event occurs.
     *
     * @param touchEvent the touch input event
     */
    public void onTouchDragged(Input.TouchEvent touchEvent) {
    }

    @Override
    public void onRemove() {
        super.onRemove();

        setBounds(0f, 0f, 0f, 0f);
    }

    /**
     * Defines the clickable area of the button as a rectangle.
     *
     * @param x      the x-coordinate of the GameObject
     * @param y      the y-coordinate of the GameObject
     * @param width  the width of the clickable rectangle
     * @param height the height of the clickable rectangle
     */
    public void setBounds(float x, float y, float width, float height) {
        this.boundX = x;
        this.boundY = y;
        this.boundWidth = width;
        this.boundHeight = height;
    }

    /**
     * Checks whether a point is inside the clickable area.
     *
     * @param x X coordinate of the point
     * @param y Y coordinate of the point
     * @return true if the point is within the bounds
     */
    protected boolean isInsideBounds(float x, float y) {
        return x >= boundX && x <= boundX + boundWidth && y >= boundY && y <= boundY + boundHeight;
    }

    /**
     * Returns bound X.
     */
    public float getBoundX() {
        return boundX;
    }

    /**
     * Sets bound X.
     */
    public void setBoundX(float boundX) {
        this.boundX = boundX;
    }

    /**
     * Returns bound Y.
     */
    public float getBoundY() {
        return boundY;
    }

    /**
     * Sets bound Y.
     */
    public void setBoundY(float boundY) {
        this.boundY = boundY;
    }

    /**
     * Returns bound width.
     */
    public float getBoundWidth() {
        return boundWidth;
    }

    /**
     * Sets bound width.
     */
    public void setBoundWidth(float boundWidth) {
        this.boundWidth = boundWidth;
    }

    /**
     * Returns bound height.
     */
    public float getBoundHeight() {
        return boundHeight;
    }

    /**
     * Sets bound height.
     */
    public void setBoundHeight(float boundHeight) {
        this.boundHeight = boundHeight;
    }
}
