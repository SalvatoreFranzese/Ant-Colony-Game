package com.androidgames.antcolony.game.ant.fsm.actions;

import com.androidgames.antcolony.engine.components.physics.RigidBody;
import com.androidgames.antcolony.engine.entities.GameObject;
import com.androidgames.antcolony.engine.enums.ComponentType;
import com.androidgames.antcolony.engine.fsm.interfaces.Action;
import com.androidgames.antcolony.game.GameManager;
import com.androidgames.antcolony.game.ant.components.AntMemoryComponent;
import com.google.fpl.liquidfun.Vec2;

/**
 * Action that makes the ant wander randomly in the environment.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public class WanderAction implements Action {
    @Override
    public void execute(GameObject gameObject, float deltaTime) {
        RigidBody antRigidBody = (RigidBody) gameObject.getComponent(ComponentType.PHYSICS);
        if (antRigidBody == null || antRigidBody.getBody() == null) return;

        AntMemoryComponent antMemory = (AntMemoryComponent) gameObject.getComponent(ComponentType.DATA);
        if (antMemory == null) return;

        GameObject wanderTarget = antMemory.getWanderTarget();
        if (wanderTarget == null) {
            float offsetX = (float) (Math.random() * 200 - 100);
            float offsetY = (float) (Math.random() * 200 - 100);

            float targetX = Math.max(0, Math.min(1500, gameObject.getX() + offsetX));
            float targetY = Math.max(0, Math.min(1000, gameObject.getY() + offsetY));

            wanderTarget = new GameObject();
            wanderTarget.setTransform(targetX, targetY, 0.f);
            antMemory.setWanderTarget(wanderTarget);
        }

        // Calculate the direction vector towards the food
        float dx = wanderTarget.getX() - gameObject.getX();
        float dy = wanderTarget.getY() - gameObject.getY();
        float distance = (float) Math.sqrt(dx * dx + dy * dy);

        if (distance < 20f) {
            antMemory.getWanderTarget().destroy();
            antMemory.setWanderTarget(null);
            return;
        }

        // Normalize the direction vector to get a unit vector
        float dirX = dx / distance;
        float dirY = dy / distance;

        // Calculate the angle in degrees the ant should face (note the negative signs for orientation)
        float angle = (float) Math.toDegrees(Math.atan2(-dirX, -dirY));
        gameObject.setRotation(angle);

        // Set the linear velocity of the ant's rigid body to move it towards the food
        antRigidBody.getBody().setLinearVelocity(new Vec2(dirX * GameManager.getInstance().getAntSpeed(), dirY * GameManager.getInstance().getAntSpeed()));

        // Update the rigid body's rotation to match the movement direction
        antRigidBody.getBody().setTransform(antRigidBody.getBody().getPosition(), (float) Math.toRadians(angle));
    }
}
