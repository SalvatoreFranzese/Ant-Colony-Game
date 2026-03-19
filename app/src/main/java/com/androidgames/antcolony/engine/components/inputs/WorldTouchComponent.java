package com.androidgames.antcolony.engine.components.inputs;

import com.androidgames.antcolony.engine.components.CameraComponent;
import com.androidgames.antcolony.engine.utils.TouchUtils;
import com.badlogic.androidgames.framework.Input;

/**
 * Input component that handles touch interaction in world space.
 * Converts screen coordinates using the camera and
 * triggers callbacks if inside owner bounds.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public class WorldTouchComponent extends TouchableComponent {

    /**
     * Touch down callback.
     */
    private Runnable onTouchDown;

    /**
     * Touch up callback.
     */
    private Runnable onTouchUp;

    /**
     * Interaction width in world units.
     */
    private float boundWidth;

    /**
     * Interaction height in world units.
     */
    private float boundHeight;

    /**
     * Camera for screen-to-world conversion.
     */
    private CameraComponent camera;

    /**
     * Screen width in pixels.
     */
    private int screenWidth;

    /**
     * Screen height in pixels.
     */
    private int screenHeight;

    /**
     * Sets touch down callback.
     */
    public void setOnTouchDown(Runnable onTouchDown) {
        this.onTouchDown = onTouchDown;
    }

    /**
     * Sets touch up callback.
     */
    public void setOnTouchUp(Runnable onTouchUp) {
        this.onTouchUp = onTouchUp;
    }

    /**
     * Sets camera and screen size.
     */
    public void setCamera(CameraComponent camera, int screenWidth, int screenHeight) {
        this.camera = camera;
        this.screenWidth = screenWidth;
        this.screenHeight = screenHeight;
    }

    /**
     * Sets world-space bounds size.
     */
    public void setBounds(float width, float height) {
        this.boundWidth = width;
        this.boundHeight = height;
    }

    /**
     * Handles touch down event.
     */
    @Override
    public void onTouchDown(Input.TouchEvent touchEvent) {
        super.onTouchDown(touchEvent);

        if (onTouchDown == null || camera == null) return;

        float[] worldPos = TouchUtils.screenToWorldWithZoom(touchEvent.x, touchEvent.y, screenWidth, screenHeight, camera.getX(), camera.getY(), camera.getZoom());

        if (isInsideBounds(worldPos[0], worldPos[1])) {
            onTouchDown.run();
        }
    }

    /**
     * Handles touch up event.
     */
    @Override
    public void onTouchUp(Input.TouchEvent touchEvent) {
        super.onTouchUp(touchEvent);

        if (onTouchUp == null || camera == null) return;

        float[] worldPos = TouchUtils.screenToWorldWithZoom(touchEvent.x, touchEvent.y, screenWidth, screenHeight, camera.getX(), camera.getY(), camera.getZoom());

        if (isInsideBounds(worldPos[0], worldPos[1])) {
            onTouchUp.run();
        }
    }

    /**
     * Checks if world position is inside centered owner bounds.
     */
    @Override
    protected boolean isInsideBounds(float touchX, float touchY) {
        if (getOwner() == null) return false;

        float goX = getOwner().getX();
        float goY = getOwner().getY();

        return touchX >= goX - boundWidth / 2f && touchX <= goX + boundWidth / 2f &&
                touchY >= goY - boundHeight / 2f && touchY <= goY + boundHeight / 2f;
    }
}