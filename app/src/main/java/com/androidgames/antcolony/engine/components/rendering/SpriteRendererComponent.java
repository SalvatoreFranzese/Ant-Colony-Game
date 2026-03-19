package com.androidgames.antcolony.engine.components.rendering;

import com.badlogic.androidgames.framework.Graphics;
import com.badlogic.androidgames.framework.Pixmap;

/**
 * Render component that draws a Pixmap (2D sprite) on screen at the position and rotation of its GameObject.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public final class SpriteRendererComponent extends RendererComponent {

    /**
     * The sprite image to render.
     */
    private Pixmap image;

    /**
     * X coordinate of the source area in the sprite sheet.
     */
    private int srcX;

    /**
     * Y coordinate of the source area in the sprite sheet.
     */
    private int srcY;

    /**
     * Width of the source area in the sprite sheet.
     */
    private int srcWidth;

    /**
     * Height of the source area in the sprite sheet.
     */
    private int srcHeight;

    /**
     * Width of the sprite in world units.
     */
    private float width;

    /**
     * Height of the sprite in world units.
     */
    private float height;

    /**
     * Horizontal pivot point, relative to sprite width.
     */
    private float pivotX;

    /**
     * Vertical pivot point, relative to sprite height.
     */
    private float pivotY;

    /**
     * Transparency of the sprite (0 = transparent, 1 = opaque)
     */
    private float alpha;

    /**
     * Creates a sprite component with default pivot (0.0, 0.0), size 1x1 and fully opaque alpha
     */
    public SpriteRendererComponent() {
        this.pivotX = 0f;
        this.pivotY = 0f;
        this.width = 1;
        this.height = 1;
        this.alpha = 1f;
    }

    /**
     * Renders the sprite at the GameObject's position and rotation.
     */
    @Override
    public void render(float deltaTime, Graphics graphics) {
        if (image == null || getOwner() == null) return;

        float screenX = getOwner().getX();
        float screenY = getOwner().getY();
        float angle = getOwner().getAngle();

        graphics.saveCanvas();
        graphics.setAlpha(alpha);
        graphics.rotateCanvas(angle, screenX, screenY);

        graphics.drawPixmap(image, screenX - pivotX * width, screenY - pivotY * height, width, height, srcX, srcY, srcWidth, srcHeight);

        graphics.restoreCanvas();
    }

    /**
     * Returns the sprite image
     */
    public Pixmap getImage() {
        return image;
    }

    /**
     * Sets the sprite image and uses the full image as default source area.
     */
    public void setImage(Pixmap image) {
        this.image = image;
        setSrcPosition(0, 0);
        setSrcSize(image.getWidth(), image.getHeight());
    }

    /**
     * Sets the top-left position of the source area in the sprite sheet.
     */
    public void setSrcPosition(int srcX, int srcY) {
        this.srcX = srcX;
        this.srcY = srcY;
    }

    /**
     * Sets the size of the source area in the sprite sheet.
     */
    public void setSrcSize(int srcWidth, int srcHeight) {
        this.srcWidth = srcWidth;
        this.srcHeight = srcHeight;
    }

    /**
     * Sets the pivot point relative to the sprite size.
     */
    public void setPivot(float x, float y) {
        this.pivotX = x;
        this.pivotY = y;
    }

    /**
     * Sets the size of the sprite in world units.
     */
    public void setSize(float width, float height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Returns the width of the sprite in world units.
     */
    public float getWidth() {
        return width;
    }

    /**
     * Returns the height of the sprite in world units.
     */
    public float getHeight() {
        return height;
    }

    /**
     * Returns the pivot point on the X axis.
     */
    public float getPivotX() {
        return pivotX;
    }

    /**
     * Returns the pivot point on the Y axis.
     */
    public float getPivotY() {
        return pivotY;
    }

    /**
     * Returns the sprite transparency.
     */
    public float getAlpha() {
        return alpha;
    }

    /**
     * Sets the sprite transparency (0 = transparent, 1 = opaque).
     */
    public void setAlpha(float alpha) {
        this.alpha = Math.max(0f, Math.min(1f, alpha));
    }

    /**
     * Removes the component and clears its image reference.
     */
    @Override
    public void onRemove() {
        super.onRemove();
        image = null;
    }
}
