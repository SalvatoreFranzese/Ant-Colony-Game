package com.androidgames.antcolony.game.ant.fsm.actions;

import com.androidgames.antcolony.engine.entities.GameObject;
import com.androidgames.antcolony.engine.enums.ComponentType;
import com.androidgames.antcolony.engine.fsm.interfaces.Action;
import com.androidgames.antcolony.game.GameManager;
import com.androidgames.antcolony.game.ant.components.AntMemoryComponent;

/**
 * Action that handles dropping food carried by an ant.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public class DropFoodAction implements Action {
    @Override
    public void execute(GameObject gameObject, float deltaTime) {
        AntMemoryComponent antMemory = (AntMemoryComponent) gameObject.getComponent(ComponentType.DATA);
        if (antMemory == null || !antMemory.isCarryingFood()) return;

        GameObject droppedFood = antMemory.dropFood();
        if (droppedFood != null) {

            GameManager.getInstance().releaseFood(droppedFood);

            GameManager.getInstance().incrementCollectedFoodCount();
            GameManager.getInstance().addTime(GameManager.getInstance().getTimeBonusPerFood());

            droppedFood.destroy();

            antMemory.setTarget(null);
        }
    }
}
