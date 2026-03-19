package com.androidgames.antcolony.engine.components;

import com.androidgames.antcolony.engine.entities.GameObject;
import com.androidgames.antcolony.engine.enums.ComponentType;
import com.badlogic.androidgames.framework.Graphics;

/**
 * Camera component that follows a target GameObject.
 * Supports smooth movement, zooming, and bounds.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public final class CameraComponent extends Component {

    /**
     * The GameObject that the camera follows.
     */
    private GameObject target;

    /**
     * Current x-coordinate of the camera in world space.
     */
    private float x;

    /**
     * Current y-coordinate of the camera in world space.
     */
    private float y;

    /**
     * Zoom factor of the camera (default = 1).
     */
    private float zoom = 1f;

    /**
     * Smooth factor for following the target (default = 0.1).
     */
    private float cameraLag = 0.1f;

    /**
     * Left boundary of the camera.
     */
    private float left = Float.NEGATIVE_INFINITY;

    /**
     * Right boundary of the camera.
     */
    private float right = Float.POSITIVE_INFINITY;

    /**
     * Bottom boundary of the camera.
     */
    private float bottom = Float.NEGATIVE_INFINITY;

    /**
     * Top boundary of the camera.
     */
    private float top = Float.POSITIVE_INFINITY;

    @Override
    public ComponentType type() {
        return ComponentType.CAMERA;
    }

    /**
     * Updates the camera position and applies transformations to the canvas.
     * This method interpolates the camera toward its target smoothly,
     * clamps it to the defined bounds, and adjusts the canvas to center the camera.
     */
    public void render(Graphics graphics) {
        if (target == null) return;

        // Smoothly interpolate camera position toward target
        x += (target.getX() - x) * cameraLag;
        y += (target.getY() - y) * cameraLag;

        // Half of the camera size in world coordinates (adjust for zoom)
        float halfWidth = graphics.getWidth() / 2f / zoom;
        float halfHeight = graphics.getHeight() / 2f / zoom;

        // Camera bounds (so it doesn't show outside the background)
        float minX = left + halfWidth;
        float maxX = right - halfWidth;
        float minY = bottom + halfHeight;
        float maxY = top - halfHeight;

        // If camera is bigger than the background, center it
        if (minX > maxX) x = (left + right) / 2f;
        else x = Math.max(minX, Math.min(maxX, x));

        if (minY > maxY) y = (bottom + top) / 2f;
        else y = Math.max(minY, Math.min(maxY, y));

        // Center the camera on screen
        float screenCenterX = graphics.getWidth() / 2f;
        float screenCenterY = graphics.getHeight() / 2f;

        // Move and scale the canvas so camera is centered
        graphics.translateCanvas(screenCenterX - x * zoom, screenCenterY - y * zoom);
        graphics.scaleCanvas(zoom, zoom);
    }

    /**
     * Returns the GameObject that the camera is currently following.
     *
     * @return the target GameObject, or null if no target is set
     */
    public GameObject getTarget() {
        return target;
    }

    /**
     * Sets the target that the camera should follow.
     *
     * @param target the target GameObject
     */
    public void setTarget(GameObject target) {
        this.target = target;
    }

    /**
     * Returns current zoom factor.
     */
    public float getZoom() {
        return zoom;
    }

    /**
     * Sets the zoom factor of the camera.
     *
     * @param zoom zoom factor (> 0.5)
     */
    public void setZoom(float zoom) {
        if (zoom < 0.5)
            throw new IllegalArgumentException("Zoom in must be > 0.5!");
        this.zoom = zoom;
    }

    /**
     * Sets the camera lag (smoothness) when following the target.
     *
     * @param cameraLag smooth factor (0 = instant, 1 = very slow)
     */
    public void setCameraLag(float cameraLag) {
        if (cameraLag < 0 || cameraLag > 1)
            throw new IllegalArgumentException("Camera lag must be between 0 and 1!");
        this.cameraLag = cameraLag;
    }

    /**
     * Sets the boundaries of the camera.
     * The camera will not move outside these limits.
     *
     * @param left   left boundary
     * @param right  right boundary
     * @param bottom bottom boundary
     * @param top    top boundary
     */
    public void setBounds(float left, float right, float bottom, float top) {
        this.left = left;
        this.right = right;
        this.bottom = bottom;
        this.top = top;
    }

    /**
     * Returns camera X position.
     */
    public float getX() {
        return x;
    }

    /**
     * Sets camera X position.
     */
    public void setX(float x) {
        this.x = x;
    }

    /**
     * Returns camera Y position.
     */
    public float getY() {
        return y;
    }

    /**
     * Sets camera Y position.
     */
    public void setY(float y) {
        this.y = y;
    }
}
