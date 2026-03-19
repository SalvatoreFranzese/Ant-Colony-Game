package com.androidgames.antcolony.engine.components.physics.colliders;

import android.graphics.Color;

import com.badlogic.androidgames.framework.Graphics;
import com.google.fpl.liquidfun.PolygonShape;
import com.google.fpl.liquidfun.Shape;

/**
 * A rectangular collider implemented using a LiquidFun PolygonShape.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public final class BoxCollider extends Collider {

    /**
     * Half of the box width in local units.
     */
    private float width;

    /**
     * Half of the box height in local units.
     */
    private float height;

    /**
     * Local X offset from the RigidBody's origin.
     */
    private float centerX;

    /**
     * Local Y offset from the RigidBody's origin.
     */
    private float centerY;

    /**
     * Local rotation of the box in degrees.
     */
    private float angle;

    private BoxCollider() {
    }

    private BoxCollider(float width, float height, float angle, float centerX, float centerY) {
        this.width = width / 2f;
        this.height = height / 2f;
        this.angle = angle;
        this.centerX = centerX;
        this.centerY = centerY;
    }

    /**
     * Creates a box collider at local position (0,0) with no rotation.
     *
     * @param width  the width of the box
     * @param height the height of the box
     */
    public static BoxCollider create(float width, float height) {
        return new BoxCollider(width, height, 0, 0, 0);
    }

    /**
     * Creates a box collider at local position (0,0) with a local rotation.
     *
     * @param width  the width of the box
     * @param height the height of the box
     * @param angle  the angle of the box
     */
    public static BoxCollider create(float width, float height, float angle) {
        return new BoxCollider(width, height, angle, 0, 0);
    }

    /**
     * Creates a box collider with a local offset and no rotation.
     *
     * @param width   the width of the box
     * @param height  the height of the box
     * @param centerX local offset on the X axis
     * @param centerY local offset on the Y axis
     */
    public static BoxCollider create(float width, float height, float centerX, float centerY) {
        return new BoxCollider(width, height, 0, centerX, centerY);
    }

    /**
     * Creates a box collider with width, height, local rotation and local offset.
     *
     * @param width   the width of the box
     * @param height  the height of the box
     * @param angle   the angle of the box
     * @param centerX local offset on the X axis
     * @param centerY local offset on the Y axis
     */
    public static BoxCollider create(float width, float height, float angle, float centerX, float centerY) {
        return new BoxCollider(width, height, angle, centerX, centerY);
    }

    /**
     * Builds and returns a LiquidFun PolygonShape.
     */
    @Override
    protected Shape createColliderShape() {
        PolygonShape box = new PolygonShape();
        box.setAsBox(width, height, centerX, centerY, (float) Math.toRadians(angle));
        return box;
    }

    /**
     * Draws the box collider for debugging.
     * The collider is drawn considering both its local rotation and the RigidBody's rotation.
     *
     * @param graphics graphics context used to render the collider outline
     */
    @Override
    public void show(Graphics graphics) {
        if (getOwner() == null) return;

        float bodyX = getOwner().getBodyPositionX();
        float bodyY = getOwner().getBodyPositionY();
        float bodyAngle = (float) Math.toDegrees(getOwner().getBodyAngle());

        float w = width * 2;
        float h = height * 2;

        float centerXWorld = bodyX + centerX;
        float centerYWorld = bodyY + centerY;

        // Rotate for collider local rotation
        graphics.saveCanvas();
        graphics.rotateCanvas(angle, centerXWorld, centerYWorld);

        // Rotate for body rotation
        graphics.saveCanvas();
        graphics.rotateCanvas(bodyAngle, bodyX, bodyY);

        graphics.drawRectOutline(centerXWorld - w / 2, centerYWorld - h / 2, w, h, Color.GREEN);

        graphics.restoreCanvas();
        graphics.restoreCanvas();
    }

    /**
     * Sets the box width.
     *
     * @param width new width
     */
    public void setWidth(float width) {
        this.width = width / 2f;
    }

    /**
     * Sets the box height.
     *
     * @param height new height
     */
    public void setHeight(float height) {
        this.height = height / 2f;
    }

    /**
     * Sets the local offset (center) of the box relative to the RigidBody.
     *
     * @param centerX local X offset
     * @param centerY local Y offset
     */
    public void setCenter(float centerX, float centerY) {
        this.centerX = centerX;
        this.centerY = centerY;
    }

    /**
     * Sets the local rotation of the box in degrees.
     *
     * @param angle local rotation angle
     */
    public void setAngle(float angle) {
        this.angle = angle;
    }
}
