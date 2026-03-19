package com.androidgames.antcolony.engine.components.rendering;

import com.androidgames.antcolony.engine.components.Component;
import com.androidgames.antcolony.engine.enums.ComponentType;
import com.badlogic.androidgames.framework.Graphics;

/**
 * Base class for all components that handle rendering elements of a GameObject.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public abstract class RendererComponent extends Component {

    /**
     * Layer index that determines the draw order.
     */
    private int layer;

    /**
     * True if this component is part of UI.
     */
    private boolean isUIElement = false;

    @Override
    public ComponentType type() {
        return ComponentType.RENDERER;
    }

    /**
     * Draws the component on screen.
     *
     * @param deltaTime the time elapsed since the last frame update
     * @param graphics  used to draw onto the screen
     */
    public abstract void render(float deltaTime, Graphics graphics);

    /**
     * Returns the rendering layer of this component.
     * Lower values place the component behind others, higher values place it in front.
     */
    public final int getLayer() {
        return layer;
    }

    /**
     * Sets the rendering layer of this component.
     * Lower values place the component behind others, higher values place it in front.
     *
     * @param layer the new layer index
     */
    public final void setLayer(int layer) {
        this.layer = layer;
    }

    /**
     * Sets whether this component is a UI element.
     */
    public void setIsUIElement(boolean isUIElement) {
        this.isUIElement = isUIElement;
    }

    /**
     * Returns true if this component is a UI element.
     */
    public boolean isUIElement() {
        return isUIElement;
    }

    @Override
    public void onRemove() {
        super.onRemove();
        layer = 0;
    }
}
