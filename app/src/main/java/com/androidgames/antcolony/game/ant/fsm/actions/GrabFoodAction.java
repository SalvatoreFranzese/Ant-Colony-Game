package com.androidgames.antcolony.game.ant.fsm.actions;

import com.androidgames.antcolony.engine.components.physics.RigidBody;
import com.androidgames.antcolony.engine.components.physics.joints.RevoluteJoint;
import com.androidgames.antcolony.engine.entities.GameObject;
import com.androidgames.antcolony.engine.enums.ComponentType;
import com.androidgames.antcolony.engine.fsm.interfaces.Action;
import com.androidgames.antcolony.game.GameManager;
import com.androidgames.antcolony.game.ant.components.AntMemoryComponent;

/**
 * Action that handles picking up food for an ant.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public class GrabFoodAction implements Action {
    @Override
    public void execute(GameObject gameObject, float deltaTime) {
        AntMemoryComponent antMemory = (AntMemoryComponent) gameObject.getComponent(ComponentType.DATA);
        if (antMemory == null || antMemory.isCarryingFood()) return;

        RigidBody antRigidBody = (RigidBody) gameObject.getComponent(ComponentType.PHYSICS);
        if (antRigidBody == null) return;

        GameObject target = antMemory.getTarget();

        if (target == null) {
            target = GameManager.getInstance().claimClosestUnclaimedFood(gameObject);
            if (target != null && GameManager.getInstance().claimFood(target, gameObject)) {
                antMemory.setTarget(target);
            }
        }

        if (target == null) return;

        antMemory.pickUpFood(target);
        antMemory.setTarget(GameManager.getInstance().getAntNest());

        RigidBody foodRigidBody = (RigidBody) target.getComponent(ComponentType.PHYSICS);
        if (foodRigidBody == null) return;

        // Attaches the food to the ant
        RevoluteJoint revoluteJoint = RevoluteJoint.createJoint(foodRigidBody);
        antRigidBody.addJoint(revoluteJoint);
    }
}
