package com.androidgames.antcolony.game;

import com.androidgames.antcolony.engine.entities.GameObject;
import com.androidgames.antcolony.engine.utils.Perception;
import com.androidgames.antcolony.game.scenes.Level;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Singleton class that manages the global game state.
 * Handles food management, ant stats, level timer and game progression.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public final class GameManager {

    /**
     * Singleton instance of the GameManager.
     */
    private static GameManager instance;

    private Level currentLevel;

    /**
     * Reference to the anthill GameObject representing the ant's home.
     */
    private GameObject antNest;

    /**
     * List of foods currently available in the game world.
     */
    private final List<GameObject> availableFoods = new ArrayList<>(60);

    /**
     * Mapping of foods that have been claimed by ants.
     * This prevents multiple ants from claiming the same food simultaneously.
     */
    private final Map<GameObject, GameObject> claimedFoods = new HashMap<>();

    private int antNestLevelToWin;
    private float levelTimeRemaining;
    private int startingAnts;
    private int startingFood;
    private int antNestLevel;
    private float antSpeed;
    private float baseAntSpeed;
    private float antBoostSpeed;
    private float antBoostDuration;
    private int foodSpawnAmount;
    private float foodSpawnInterval;
    private int barrelSpawnAmount;
    private float barrelSpawnInterval;
    private int foodCostForAddingAnts;
    private int foodCostForAntBoost;
    private int antCostIncrement;
    private int boostCostIncrement;
    private float timeBonusPerFood;
    private float timePenaltyPerAntDestroyed;
    private float rainStartDelay;
    private float rainDuration;

    /**
     * Number of foods collected so far.
     */
    private int collectedFoodCount = 0;

    private boolean isRaining = false;

    private GameManager() {
    }

    /**
     * Returns the singleton instance of GameManager.
     *
     * @return the single GameManager instance
     */
    public static synchronized GameManager getInstance() {
        if (instance == null) instance = new GameManager();
        return instance;
    }

    /*
     * =====================
     * LEVEL MANAGEMENT
     * =====================
     */

    /**
     * Returns the currently active game level.
     */
    public Level getCurrentLevel() {
        return currentLevel;
    }

    /**
     * Sets the current game level.
     */
    public void setCurrentLevel(Level level) {
        currentLevel = level;
    }

    /**
     * Returns true if the level timer has finished.
     */
    public boolean isLevelTimeFinished() {
        return levelTimeRemaining <= 0;
    }

    /**
     * Resets the level state, clearing all foods and collected food count.
     */
    public void resetLevel() {
        availableFoods.clear();
        claimedFoods.clear();
        collectedFoodCount = 0;
        isRaining = false;
    }

    /*
     * =====================
     * ANT MANAGEMENT
     * =====================
     */

    public int getStartingAnts() {
        return startingAnts;
    }

    public void setStartingAnts(int startingAnts) {
        this.startingAnts = startingAnts;
    }

    /**
     * Sets the base speed of ants and resets the current speed.
     */
    public void setBaseAntSpeed(float speed) {
        antSpeed = speed;
        baseAntSpeed = speed;
    }

    /**
     * Temporarily increases the ants speed using the boost value.
     */
    public void boostAntSpeed() {
        antSpeed = antBoostSpeed;
    }

    /**
     * Temporarily reduces the speed of the ants to a quarter of their current speed.
     * This can be used to simulate effects like rain, obstacles, or fatigue.
     */
    public void reduceAntSpeed() {
        antSpeed /= 4;
    }

    /**
     * Resets the ant speed to the base value.
     */
    public void resetAntSpeed() {
        antSpeed = baseAntSpeed;
    }

    public float getAntSpeed() {
        return antSpeed;
    }

    public void setAntBoostSpeed(float boostSpeed) {
        antBoostSpeed = boostSpeed;
    }

    public float getAntBoostDuration() {
        return antBoostDuration;
    }

    public void setAntBoostDuration(float duration) {
        antBoostDuration = duration;
    }

    /*
     * =====================
     * TIMER MANAGEMENT
     * =====================
     */

    /**
     * Sets the level timer in seconds.
     */
    public void setLevelTime(float time) {
        levelTimeRemaining = time;
    }

    /**
     * Updates the level timer by reducing deltaTime seconds.
     */
    public void updateTimer(float deltaTime) {
        if (levelTimeRemaining <= 0) return;
        levelTimeRemaining -= deltaTime;
        if (levelTimeRemaining < 0) levelTimeRemaining = 0;
    }

    /**
     * Adds extra time to the level timer.
     */
    public void addTime(float seconds) {
        if (seconds <= 0) return;
        levelTimeRemaining += seconds;
    }

    /**
     * Decreases the remaining level time by the specified number of seconds.
     *
     * @param seconds the amount of time to remove; must be positive
     */
    public void decreaseTime(float seconds) {
        if (seconds <= 0) return;
        levelTimeRemaining -= seconds;
        if (levelTimeRemaining < 0) levelTimeRemaining = 0;
    }

    /**
     * Returns the remaining minutes of the level timer.
     */
    public int getTimerMinutes() {
        return (int) (levelTimeRemaining / 60);
    }

    /**
     * Returns the remaining seconds of the level timer.
     */
    public int getTimerSeconds() {
        return (int) (levelTimeRemaining % 60);
    }

    /**
     * Returns the level timer formatted as mm:ss.
     */
    public String getFormattedTimer() {
        return String.format(Locale.ITALY, "%02d:%02d", getTimerMinutes(), getTimerSeconds());
    }

    public float getTimeBonusPerFood() {
        return timeBonusPerFood;
    }

    public void setTimeBonusPerFood(float time) {
        timeBonusPerFood = time;
    }

    public float getTimePenaltyPerAntDestroyed() {
        return timePenaltyPerAntDestroyed;
    }

    public void setTimePenaltyPerAntDestroyed(float timePenaltyPerAntDestroyed) {
        this.timePenaltyPerAntDestroyed = timePenaltyPerAntDestroyed;
    }

    /*
     * =====================
     * FOOD MANAGEMENT
     * =====================
     */

    public int getStartingFood() {
        return startingFood;
    }

    public void setStartingFood(int startingFood) {
        this.startingFood = startingFood;
    }

    /**
     * Returns an unmodifiable list of available foods.
     */
    public List<GameObject> getAvailableFoods() {
        return Collections.unmodifiableList(availableFoods);
    }

    /**
     * Returns an unmodifiable set of claimed foods.
     */
    public Map<GameObject, GameObject> getClaimedFoods() {
        return Collections.unmodifiableMap(claimedFoods);
    }

    /**
     * Registers a new food in the game.
     */
    public synchronized void registerFood(GameObject food) {
        if (food == null) return;
        availableFoods.add(food);
    }

    /**
     * Claims the closest available food for the given ant.
     * The food is marked as claimed.
     */
    public synchronized GameObject claimClosestUnclaimedFood(GameObject ant) {
        if (ant == null) return null;

        GameObject closestFood = null;
        float minDistance = Float.MAX_VALUE;

        for (GameObject food : availableFoods) {
            // Ignore the food already claimed
            if (isFoodClaimed(food)) continue;

            float distance = Perception.distance(ant, food);
            if (distance < minDistance) {
                minDistance = distance;
                closestFood = food;
            }
        }

        if (closestFood != null) claimFood(closestFood, ant);

        return closestFood;
    }

    /**
     * Marks food as claimed.
     *
     * @param food the food to claim
     */
    public synchronized boolean claimFood(GameObject food, GameObject ant) {
        if (food == null || ant == null) return false;

        if (!isFoodClaimed(food)) {
            claimedFoods.put(food, ant);
            return true;
        }

        return false;
    }

    /**
     * Marks food as unclaimed.
     *
     * @param food the food to release
     */
    public synchronized void unclaimFood(GameObject food) {
        if (food == null) return;
        claimedFoods.remove(food);
    }

    /**
     * Checks if food is claimed.
     */
    public boolean isFoodClaimed(GameObject food) {
        return claimedFoods.containsKey(food);
    }

    /**
     * Returns the ant that has claimed the given food.
     *
     * @param food the food to check
     * @return the ant GameObject that claimed the food, or null if not claimed
     */
    public synchronized GameObject getClaimingAnt(GameObject food) {
        if (food == null) return null;
        return claimedFoods.get(food);
    }

    /**
     * Removes food from both available and claimed sets.
     */
    public synchronized void releaseFood(GameObject food) {
        if (food == null) return;
        claimedFoods.remove(food);
        availableFoods.remove(food);
    }

    /**
     * Increments the count of collected foods.
     */
    public void incrementCollectedFoodCount() {
        collectedFoodCount++;
    }

    /**
     * Decreases the collected food count safely (minimum 0).
     */
    public void decreaseCollectedFoodCount(int quantity) {
        if (quantity <= 0) return;
        collectedFoodCount -= quantity;
        if (collectedFoodCount < 0) collectedFoodCount = 0;
    }

    /**
     * Returns the number of collected foods.
     */
    public int getCollectedFoodCount() {
        return collectedFoodCount;
    }

    /*
     * =====================
     * ANT NEST MANAGEMENT
     * =====================
     */

    /**
     * Returns the target ant nest level required for victory.
     *
     * @return the ant nest level that must be reached to win the game
     */
    public int getAntNestLevelToWin() {
        return antNestLevelToWin;
    }

    public void setAntNestLevelToWin(int antNestLevelToWin) {
        this.antNestLevelToWin = antNestLevelToWin;
    }

    /**
     * Returns the ant nest object present in the game world.
     */
    public GameObject getAntNest() {
        return antNest;
    }

    /**
     * Registers the ant nest in the game world.
     */
    public void registerAntNest(GameObject nest) {
        antNest = nest;
    }

    public int getAntNestLevel() {
        return antNestLevel;
    }

    public void setAntNestLevel(int level) {
        antNestLevel = level;
    }

    /**
     * Increases the ant nest level and dynamically scales game difficulty.
     */
    public void levelUpAntNest() {
        antNestLevel++;

        foodCostForAddingAnts += antCostIncrement;
        foodCostForAntBoost += boostCostIncrement;

        foodSpawnAmount += 1;
        foodSpawnInterval -= 0.25f;
        foodSpawnAmount = Math.min(60, foodSpawnAmount);
        foodSpawnInterval = Math.max(14, foodSpawnInterval);

        rainDuration += 0.12f;
        rainStartDelay -= 0.20f;
        rainDuration = Math.min(15, rainDuration);
        rainStartDelay = Math.max(18, rainStartDelay);
    }

    /**
     * Checks whether the player has reached the victory condition.
     */
    public boolean isVictoryReached() {
        return antNestLevel >= antNestLevelToWin;
    }

    /*
     * =====================
     * ACTION MANAGEMENT
     * =====================
     */

    public int getFoodCostForAddingAnts() {
        return foodCostForAddingAnts;
    }

    public void setFoodCostForAddingAnts(int cost) {
        foodCostForAddingAnts = cost;
    }

    public int getFoodCostForAntBoost() {
        return foodCostForAntBoost;
    }

    public void setFoodCostForAntBoost(int cost) {
        foodCostForAntBoost = cost;
    }

    public int getAntCostIncrement() {
        return antCostIncrement;
    }

    public void setAntCostIncrement(int antCostIncrement) {
        this.antCostIncrement = antCostIncrement;
    }

    public int getBoostCostIncrement() {
        return boostCostIncrement;
    }

    public void setBoostCostIncrement(int boostCostIncrement) {
        this.boostCostIncrement = boostCostIncrement;
    }

    /*
     * =====================
     * SPAWN SETTINGS
     * =====================
     */

    public int getFoodSpawnAmount() {
        return foodSpawnAmount;
    }

    public void setFoodSpawnAmount(int foodSpawnAmount) {
        this.foodSpawnAmount = foodSpawnAmount;
    }

    public float getFoodSpawnInterval() {
        return foodSpawnInterval;
    }

    public void setFoodSpawnInterval(float foodSpawnInterval) {
        this.foodSpawnInterval = foodSpawnInterval;
    }

    public int getBarrelSpawnAmount() {
        return barrelSpawnAmount;
    }

    public void setBarrelSpawnAmount(int barrelSpawnAmount) {
        this.barrelSpawnAmount = barrelSpawnAmount;
    }

    public float getBarrelSpawnInterval() {
        return barrelSpawnInterval;
    }

    public void setBarrelSpawnInterval(float barrelSpawnInterval) {
        this.barrelSpawnInterval = barrelSpawnInterval;
    }

    /*
     * =====================
     * WEATHER MANAGEMENT
     * =====================
     */

    /**
     * Returns true if the rain effect is currently active.
     */
    public boolean isRaining() {
        return isRaining;
    }

    /**
     * Enables or disables the rain effect.
     */
    public void setRaining(boolean raining) {
        isRaining = raining;
    }

    public float getRainStartDelay() {
        return rainStartDelay;
    }

    public void setRainStartDelay(float rainStartDelay) {
        this.rainStartDelay = rainStartDelay;
    }

    public float getRainDuration() {
        return rainDuration;
    }

    public void setRainDuration(float rainDuration) {
        this.rainDuration = rainDuration;
    }
}
