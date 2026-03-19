package com.androidgames.antcolony.engine.components.physics.colliders;

import android.graphics.Color;

import com.badlogic.androidgames.framework.Graphics;
import com.google.fpl.liquidfun.PolygonShape;
import com.google.fpl.liquidfun.Shape;

/**
 * A triangle collider implemented using a LiquidFun PolygonShape.
 * <p>
 * The triangle is defined by three vertices in local space:
 * <ul>
 *   <li>(firstVertexX, firstVertexY) – top vertex</li>
 *   <li>(secondVertexX, secondVertexY) – bottom-left vertex</li>
 *   <li>(thirdVertexX, thirdVertexY) – bottom-right vertex</li>
 * </ul>
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public final class TriangleCollider extends Collider {

    private float firstVertexX;
    private float firstVertexY;
    private float secondVertexX;
    private float secondVertexY;
    private float thirdVertexX;
    private float thirdVertexY;

    private TriangleCollider() {
    }

    private TriangleCollider(float firstVertexX, float firstVertexY, float secondVertexX, float secondVertexY, float thirdVertexX, float thirdVertexY) {
        this.firstVertexX = firstVertexX;
        this.firstVertexY = firstVertexY;
        this.secondVertexX = secondVertexX;
        this.secondVertexY = secondVertexY;
        this.thirdVertexX = thirdVertexX;
        this.thirdVertexY = thirdVertexY;
    }

    /**
     * Factory method for creating a TriangleCollider instance.
     *
     * @param firstVertexX  X coordinate of the top vertex
     * @param firstVertexY  Y coordinate of the top vertex
     * @param secondVertexX X coordinate of the bottom-left vertex
     * @param secondVertexY Y coordinate of the bottom-left vertex
     * @param thirdVertexX  X coordinate of the bottom-right vertex
     * @param thirdVertexY  Y coordinate of the bottom-right vertex
     * @return a new TriangleCollider instance
     */
    public static TriangleCollider create(float firstVertexX, float firstVertexY, float secondVertexX, float secondVertexY, float thirdVertexX, float thirdVertexY) {
        return new TriangleCollider(firstVertexX, firstVertexY, secondVertexX, secondVertexY, thirdVertexX, thirdVertexY);
    }

    /**
     * Builds and returns a LiquidFun PolygonShape that represents a triangle.
     */
    @Override
    protected Shape createColliderShape() {
        PolygonShape triangle = new PolygonShape();
        triangle.setAsTriangle(firstVertexX, firstVertexY, secondVertexX, secondVertexY, thirdVertexX, thirdVertexY);
        return triangle;
    }

    /**
     * Draws the triangle collider for debugging purposes.
     * The collider is drawn using the RigidBody's position as the reference point.
     *
     * @param graphics graphics context used to render the collider outline
     */
    @Override
    public void show(Graphics graphics) {
        if (getOwner() == null) return;

        float x = getOwner().getBodyPositionX();
        float y = getOwner().getBodyPositionY();

        graphics.drawLine(x + firstVertexX, y + firstVertexY, x + secondVertexX, y + secondVertexY, Color.GREEN);
        graphics.drawLine(x + secondVertexX, y + secondVertexY, x + thirdVertexX, y + thirdVertexY, Color.GREEN);
        graphics.drawLine(x + thirdVertexX, y + thirdVertexY, x + firstVertexX, y + firstVertexY, Color.GREEN);
    }


    /**
     * Returns the X coordinate of the top vertex.
     */
    public float getFirstVertexX() {
        return firstVertexX;
    }

    /**
     * Sets the X coordinate of the top vertex.
     */
    public void setFirstVertexX(float firstVertexX) {
        this.firstVertexX = firstVertexX;
    }

    /**
     * Returns the Y coordinate of the top vertex.
     */
    public float getFirstVertexY() {
        return firstVertexY;
    }

    /**
     * Sets the Y coordinate of the top vertex.
     */
    public void setFirstVertexY(float firstVertexY) {
        this.firstVertexY = firstVertexY;
    }

    /**
     * Returns the X coordinate of the bottom-left vertex.
     */
    public float getSecondVertexX() {
        return secondVertexX;
    }

    /**
     * Sets the X coordinate of the bottom-left vertex.
     */
    public void setSecondVertexX(float secondVertexX) {
        this.secondVertexX = secondVertexX;
    }

    /**
     * Returns the Y coordinate of the bottom-left vertex.
     */
    public float getSecondVertexY() {
        return secondVertexY;
    }

    /**
     * Sets the Y coordinate of the bottom-left vertex.
     */
    public void setSecondVertexY(float secondVertexY) {
        this.secondVertexY = secondVertexY;
    }

    /**
     * Returns the X coordinate of the bottom-right vertex.
     */
    public float getThirdVertexX() {
        return thirdVertexX;
    }

    /**
     * Sets the X coordinate of the bottom-right vertex.
     */
    public void setThirdVertexX(float thirdVertexX) {
        this.thirdVertexX = thirdVertexX;
    }

    /**
     * Returns the Y coordinate of the bottom-right vertex.
     */
    public float getThirdVertexY() {
        return thirdVertexY;
    }

    /**
     * Sets the Y coordinate of the bottom-right vertex.
     */
    public void setThirdVertexY(float thirdVertexY) {
        this.thirdVertexY = thirdVertexY;
    }
}
