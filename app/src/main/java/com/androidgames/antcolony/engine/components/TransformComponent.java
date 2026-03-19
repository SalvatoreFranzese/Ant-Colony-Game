package com.androidgames.antcolony.engine.components;

import com.androidgames.antcolony.engine.enums.ComponentType;

/**
 * Component that stores the spatial transform of a GameObject.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public final class TransformComponent extends Component {
    private float x;
    private float y;
    private float angle;

    public TransformComponent() {
        this.x = 0f;
        this.y = 0f;
        this.angle = 0f;
    }

    @Override
    public ComponentType type() {
        return ComponentType.TRANSFORM;
    }

    /**
     * Returns the x-coordinate of this GameObject.
     */
    public float getX() {
        return x;
    }

    /**
     * Sets the x-coordinate of this GameObject.
     */
    public void setX(float x) {
        this.x = x;
    }

    /**
     * Returns the y-coordinate of this GameObject.
     */
    public float getY() {
        return y;
    }

    /**
     * Sets the y-coordinate of this GameObject.
     */
    public void setY(float y) {
        this.y = y;
    }

    /**
     * Returns the angle of this GameObject.
     */
    public float getAngle() {
        return angle;
    }

    /**
     * Sets the rotation angle in degrees of this GameObject.
     */
    public void setAngle(float angle) {
        this.angle = angle;
    }
}
