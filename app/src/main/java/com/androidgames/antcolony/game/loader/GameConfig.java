package com.androidgames.antcolony.game.loader;

/**
 * Represents the configuration parameters of a game level.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public final class GameConfig {
    private int antNestLevelToWin;
    private float levelTime;
    private int startingAnts;
    private int startingFood;
    private int startingAntNestLevel;
    private float antSpeed;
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

    public int getAntNestLevelToWin() {
        return antNestLevelToWin;
    }

    public void setAntNestLevelToWin(int antNestLevelToWin) {
        this.antNestLevelToWin = antNestLevelToWin;
    }

    public float getLevelTime() {
        return levelTime;
    }

    public void setLevelTime(float levelTime) {
        this.levelTime = levelTime;
    }

    public int getStartingAnts() {
        return startingAnts;
    }

    public void setStartingAnts(int startingAnts) {
        this.startingAnts = startingAnts;
    }

    public int getStartingFood() {
        return startingFood;
    }

    public void setStartingFood(int startingFood) {
        this.startingFood = startingFood;
    }

    public int getStartingAntNestLevel() {
        return startingAntNestLevel;
    }

    public void setStartingAntNestLevel(int startingAntNestLevel) {
        this.startingAntNestLevel = startingAntNestLevel;
    }

    public float getAntSpeed() {
        return antSpeed;
    }

    public void setAntSpeed(float antSpeed) {
        this.antSpeed = antSpeed;
    }

    public float getAntBoostSpeed() {
        return antBoostSpeed;
    }

    public void setAntBoostSpeed(float antBoostSpeed) {
        this.antBoostSpeed = antBoostSpeed;
    }

    public float getAntBoostDuration() {
        return antBoostDuration;
    }

    public void setAntBoostDuration(float antBoostDuration) {
        this.antBoostDuration = antBoostDuration;
    }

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

    public int getFoodCostForAddingAnts() {
        return foodCostForAddingAnts;
    }

    public void setFoodCostForAddingAnts(int foodCostForAddingAnts) {
        this.foodCostForAddingAnts = foodCostForAddingAnts;
    }

    public int getFoodCostForAntBoost() {
        return foodCostForAntBoost;
    }

    public void setFoodCostForAntBoost(int foodCostForAntBoost) {
        this.foodCostForAntBoost = foodCostForAntBoost;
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

    public float getTimeBonusPerFood() {
        return timeBonusPerFood;
    }

    public void setTimeBonusPerFood(float timeBonusPerFood) {
        this.timeBonusPerFood = timeBonusPerFood;
    }

    public float getTimePenaltyPerAntDestroyed() {
        return timePenaltyPerAntDestroyed;
    }

    public void setTimePenaltyPerAntDestroyed(float timePenaltyPerAntDestroyed) {
        this.timePenaltyPerAntDestroyed = timePenaltyPerAntDestroyed;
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
