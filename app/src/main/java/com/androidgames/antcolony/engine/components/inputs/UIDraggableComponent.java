package com.androidgames.antcolony.engine.components.inputs;

import com.androidgames.antcolony.engine.components.physics.RigidBody;
import com.androidgames.antcolony.engine.enums.ComponentType;
import com.badlogic.androidgames.framework.Input;
import com.google.fpl.liquidfun.Vec2;

/**
 * Component that allows a UI element to be dragged by touch.
 *
 * @author Salvatore
 * @version 1.0
 */
public class UIDraggableComponent extends TouchableComponent {

    /**
     * Conversion factor from pixels to physics meters.
     */
    private static final float PIXELS_PER_METER = 50f;

    /**
     * Speed multiplier for moving the rigid body towards the touch position.
     */
    private static final float SPEED = 5f;

    /**
     * Handles a touch drag event.
     */
    @Override
    public void onTouchDragged(Input.TouchEvent touchEvent) {
        super.onTouchDragged(touchEvent);

        if (!isInsideBounds(touchEvent.x, touchEvent.y))
            return;

        RigidBody rigidBody = (RigidBody) getOwner().getComponent(ComponentType.PHYSICS);
        if (rigidBody == null) return;

        float targetX = touchEvent.x / PIXELS_PER_METER;
        float targetY = touchEvent.y / PIXELS_PER_METER;

        // Move the body towards the touch position
        rigidBody.setLinearVelocity(new Vec2(
                (targetX - rigidBody.getBodyPositionX()) * SPEED,
                (targetY - rigidBody.getBodyPositionY()) * SPEED
        ));
        rigidBody.setBodyTransform(targetX, targetY);
    }
}
