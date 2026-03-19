package com.androidgames.antcolony.engine.components.physics.colliders;

import android.graphics.Color;

import com.badlogic.androidgames.framework.Graphics;
import com.google.fpl.liquidfun.CircleShape;
import com.google.fpl.liquidfun.Shape;

/**
 * A circular collider implemented using a LiquidFun CircleShape.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public final class CircleCollider extends Collider {

    /**
     * Radius of the circle in world units.
     */
    private float radius;

    private CircleCollider() {
    }

    private CircleCollider(float radius) {
        this.radius = radius;
    }

    /**
     * Creates a circle collider with the given radius.
     *
     * @param radius the radius of the circle
     */
    public static CircleCollider create(float radius) {
        return new CircleCollider(radius);
    }

    /**
     * Builds and returns a LiquidFun CircleShape.
     */
    @Override
    protected Shape createColliderShape() {
        CircleShape circle = new CircleShape();
        circle.setRadius(radius);
        return circle;
    }

    /**
     * Draws the circle collider for debugging purposes.
     * The collider is drawn at the RigidBody's position.
     *
     * @param graphics graphics context used to render the collider outline
     */
    @Override
    public void show(Graphics graphics) {
        if (getOwner() == null) return;

        float x = getOwner().getBodyPositionX();
        float y = getOwner().getBodyPositionY();

        graphics.drawCircleOutline(x + radius, y + radius, radius, Color.GREEN);
    }

    /**
     * Sets the radius of the circle collider.
     *
     * @param radius new radius
     */
    public void setRadius(float radius) {
        this.radius = radius;
    }
}
