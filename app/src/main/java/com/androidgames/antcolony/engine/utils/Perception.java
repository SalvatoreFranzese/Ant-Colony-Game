package com.androidgames.antcolony.engine.utils;

import com.androidgames.antcolony.engine.entities.GameObject;

/**
 * Utility class for perception-related calculations between GameObjects.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public final class Perception {
    private Perception() {
    }

    /**
     * Calculates the Euclidean distance between two GameObjects.
     *
     * @param a the first GameObject
     * @param b the second GameObject
     * @return the distance between a and b
     */
    public static float distance(GameObject a, GameObject b) {
        if (a == null || b == null) return -1;

        float distanceX = a.getX() - b.getX();
        float distanceY = a.getY() - b.getY();

        return (float) Math.sqrt(distanceX * distanceX + distanceY * distanceY);
    }

    /**
     * Calculates the Euclidean distance between two points.
     *
     * @param x1 the x-coordinate of the first point
     * @param y1 the y-coordinate of the first point
     * @param x2 the x-coordinate of the second point
     * @param y2 the y-coordinate of the second point
     * @return the distance between the two points
     */
    public static float distance(float x1, float y1, float x2, float y2) {
        return (float) Math.sqrt((x1 - x2) * (x1 - x2) + (y1 - y2) * (y1 - y2));
    }

    /**
     * Calculates the squared distance between two GameObjects.
     * Useful when you want to avoid computing the square root for efficiency.
     *
     * @param a the first GameObject
     * @param b the second GameObject
     * @return the squared distance between a and b
     */
    public static float squaredDistance(GameObject a, GameObject b) {
        if (a == null || b == null) return -1;

        float distanceX = a.getX() - b.getX();
        float distanceY = a.getY() - b.getY();

        return (distanceX * distanceX) + (distanceY * distanceY);
    }

    /**
     * Calculates the squared distance between two points.
     *
     * @param x1 the x-coordinate of the first point
     * @param y1 the y-coordinate of the first point
     * @param x2 the x-coordinate of the second point
     * @param y2 the y-coordinate of the second point
     * @return the squared distance between the two points
     */
    public static float squaredDistance(float x1, float y1, float x2, float y2) {
        return (x1 - x2) * (x1 - x2) + (y1 - y2) * (y1 - y2);
    }

    /**
     * Checks if the observer can see the target within a given visibility range.
     *
     * @param observer        the observing GameObject
     * @param target          the target GameObject
     * @param visibilityRange the maximum visible distance
     * @return true if the target is within visibility range
     */
    public static boolean canSee(GameObject observer, GameObject target, float visibilityRange) {
        return distance(observer, target) <= visibilityRange;
    }

    /**
     * Checks if the actor can interact with the target within a given interaction range.
     *
     * @param actor            the acting GameObject
     * @param target           the target GameObject
     * @param interactionRange the maximum interaction distance
     * @return true if the target is within interaction range
     */
    public static boolean canInteract(GameObject actor, GameObject target, float interactionRange) {
        return distance(actor, target) <= interactionRange;
    }

    /**
     * Checks if the actor is at the same position as the target, within a given threshold.
     *
     * @param actor     the GameObject to check
     * @param target    the target GameObject
     * @param threshold the maximum allowed distance to be considered "at the position"
     * @return true if actor is within threshold distance of target
     */
    public static boolean isAtPosition(GameObject actor, GameObject target, float threshold) {
        return distance(actor, target) <= threshold;
    }
}