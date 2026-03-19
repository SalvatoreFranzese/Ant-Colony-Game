package com.androidgames.antcolony.game.ant.fsm.actions;

import com.androidgames.antcolony.engine.components.physics.RigidBody;
import com.androidgames.antcolony.engine.entities.GameObject;
import com.androidgames.antcolony.engine.enums.ComponentType;
import com.androidgames.antcolony.engine.fsm.interfaces.Action;
import com.androidgames.antcolony.game.GameManager;
import com.androidgames.antcolony.game.ant.components.AntMemoryComponent;
import com.google.fpl.liquidfun.Vec2;

/**
 * Action that moves an ant towards the nest.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public class MoveToNestAction implements Action {
    @Override
    public void execute(GameObject gameObject, float deltaTime) {
        RigidBody antRigidBody = (RigidBody) gameObject.getComponent(ComponentType.PHYSICS);
        if (antRigidBody == null || antRigidBody.getBody() == null) return;

        AntMemoryComponent antMemory = (AntMemoryComponent) gameObject.getComponent(ComponentType.DATA);
        if (antMemory == null) return;

        GameObject antNest = GameManager.getInstance().getAntNest();
        if (antNest == null) return;

        // Calculate the direction vector towards the ant nest
        float dx = antNest.getX() - gameObject.getX();
        float dy = antNest.getY() - gameObject.getY();
        float distance = (float) Math.sqrt(dx * dx + dy * dy);

        // If the nest is very close, stop the ant
        if (distance < 25.f) {
            antRigidBody.getBody().setLinearVelocity(new Vec2(0, 0));
            return;
        }

        // Normalize the direction vector to get a unit vector
        float dirX = dx / distance;
        float dirY = dy / distance;

        // Calculate the angle in degrees the ant should face
        float angle = (float) Math.toDegrees(Math.atan2(-dirX, -dirY));
        gameObject.setRotation(angle);

        // Set the linear velocity of the ant's rigid body to move it towards the nest
        antRigidBody.getBody().setLinearVelocity(new Vec2(dirX * GameManager.getInstance().getAntSpeed(), dirY * GameManager.getInstance().getAntSpeed()));

        // Update the rigid body's rotation to match the movement direction
        antRigidBody.getBody().setTransform(antRigidBody.getBody().getPosition(), (float) Math.toRadians(angle));
    }
}
