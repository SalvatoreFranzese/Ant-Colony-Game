package com.androidgames.antcolony.game.ant.fsm.actions;

import com.androidgames.antcolony.engine.components.physics.RigidBody;
import com.androidgames.antcolony.engine.entities.GameObject;
import com.androidgames.antcolony.engine.enums.ComponentType;
import com.androidgames.antcolony.engine.fsm.interfaces.Action;
import com.androidgames.antcolony.game.GameManager;
import com.androidgames.antcolony.game.ant.components.AntMemoryComponent;
import com.google.fpl.liquidfun.Vec2;

/**
 * Action that moves an ant towards a food target.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public class MoveToFoodAction implements Action {
    @Override
    public void execute(GameObject gameObject, float deltaTime) {
        if (gameObject == null) return;

        RigidBody antRigidBody = (RigidBody) gameObject.getComponent(ComponentType.PHYSICS);
        if (antRigidBody == null || antRigidBody.getBody() == null) return;

        AntMemoryComponent antMemory = (AntMemoryComponent) gameObject.getComponent(ComponentType.DATA);
        if (antMemory == null || antMemory.isCarryingFood()) return;

        // Retrieve the current food target stored in the ant's memory
        GameObject target = antMemory.getTarget();

        // If the ant does not have a valid target, claim the closest available food
        if (target == null) {
            target = GameManager.getInstance().claimClosestUnclaimedFood(gameObject);

            // If no food is available, stop execution
            if (target == null) return;

            antMemory.setTarget(target);
        }

        // Calculate the direction vector towards the food
        float dx = target.getX() - gameObject.getX();
        float dy = target.getY() - gameObject.getY();
        float distance = (float) Math.sqrt(dx * dx + dy * dy);

        // If the food is very close, stop the ant
        if (distance < 20f) {
            antRigidBody.getBody().setLinearVelocity(new Vec2(0, 0));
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
