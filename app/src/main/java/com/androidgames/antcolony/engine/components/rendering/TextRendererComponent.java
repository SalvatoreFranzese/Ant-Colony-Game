package com.androidgames.antcolony.engine.components.rendering;

import android.graphics.Color;
import android.graphics.Typeface;

import com.badlogic.androidgames.framework.Graphics;
import com.badlogic.androidgames.framework.Pixmap;

/**
 * Component that renders text with optional background at the GameObject's position.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public final class TextRendererComponent extends RendererComponent {

    /**
     * Text to render.
     */
    private String text;

    /**
     * Text color.
     */
    private int color;

    /**
     * Font size in pixels.
     */
    private int size;

    /**
     * Horizontal alignment.
     */
    private Graphics.HorizontalAlign horizontalAlign;

    /**
     * Vertical alignment.
     */
    private Graphics.VerticalAlign verticalAlign;

    /**
     * Typeface for the text.
     */
    private Typeface font;

    /**
     * Optional background image.
     */
    private Pixmap background;

    /**
     * Background width in world units.
     */
    private float backgroundWidth;

    /**
     * Background height in world units.
     */
    private float backgroundHeight;

    /**
     * Transparency (0 = transparent, 1 = opaque).
     */
    private float alpha;

    public TextRendererComponent() {
        this.color = Color.WHITE;
        this.size = 24;
        this.horizontalAlign = Graphics.HorizontalAlign.LEFT;
        this.verticalAlign = Graphics.VerticalAlign.CENTER;
        this.alpha = 1f;
    }

    @Override
    public void render(float deltaTime, Graphics graphics) {
        if (text == null || getOwner() == null) return;

        float screenX = getOwner().getX();
        float screenY = getOwner().getY();

        graphics.saveCanvas();
        graphics.setAlpha(alpha);

        if (background != null) {
            float bgX = screenX - backgroundWidth / 2f;
            float bgY = screenY - backgroundHeight / 2f;
            graphics.drawPixmap(background, bgX, bgY, backgroundWidth, backgroundHeight, 0, 0, background.getWidth(), background.getHeight());
        }

        graphics.drawText(text, size, font, Math.round(screenX), Math.round(screenY), horizontalAlign, verticalAlign, color);
        graphics.restoreCanvas();
    }

    /**
     * Returns the text.
     */
    public String getText() {
        return text;
    }

    /**
     * Sets the text.
     */
    public void setText(String text) {
        this.text = text;
    }

    /**
     * Returns the font size.
     */
    public int getSize() {
        return size;
    }

    /**
     * Sets the font size.
     */
    public void setSize(int size) {
        this.size = size;
    }

    /**
     * Returns horizontal alignment.
     */
    public Graphics.HorizontalAlign getHorizontalAlign() {
        return horizontalAlign;
    }

    /**
     * Sets horizontal alignment.
     */
    public void setHorizontalAlign(Graphics.HorizontalAlign horizontalAlign) {
        this.horizontalAlign = horizontalAlign;
    }

    /**
     * Returns vertical alignment.
     */
    public Graphics.VerticalAlign getVerticalAlign() {
        return verticalAlign;
    }

    /**
     * Sets vertical alignment.
     */
    public void setVerticalAlign(Graphics.VerticalAlign verticalAlign) {
        this.verticalAlign = verticalAlign;
    }

    /**
     * Returns text color.
     */
    public int getColor() {
        return color;
    }

    /**
     * Sets text color.
     */
    public void setColor(int color) {
        this.color = color;
    }

    /**
     * Returns the font.
     */
    public Typeface getFont() {
        return font;
    }

    /**
     * Sets the font.
     */
    public void setFont(Typeface font) {
        this.font = font;
    }

    /**
     * Returns the background image.
     */
    public Pixmap getBackground() {
        return background;
    }

    /**
     * Sets the background image and defaults size to the image dimensions.
     */
    public void setBackground(Pixmap background) {
        this.background = background;

        if (background != null && backgroundWidth == 0 && backgroundHeight == 0) {
            this.backgroundWidth = background.getWidth();
            this.backgroundHeight = background.getHeight();
        }
    }

    /**
     * Sets the background size.
     */
    public void setBackgroundSize(float width, float height) {
        this.backgroundWidth = width;
        this.backgroundHeight = height;
    }

    /**
     * Returns transparency (0-1).
     */
    public float getAlpha() {
        return alpha;
    }

    /**
     * Sets transparency (0 = transparent, 1 = opaque).
     */
    public void setAlpha(float alpha) {
        this.alpha = Math.max(0f, Math.min(1f, alpha));
    }
}
