package com.androidgames.antcolony.engine.components.animations;

/**
 * The Animation interface defines the basic methods required to manage an animation.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public interface Animation {

    /**
     * Starts or resumes playing the animation.
     */
    void play();

    /**
     * Stops the animation.
     */
    void stop();

    /**
     * Updates the animation based on the elapsed time (in seconds).
     *
     * @param deltaTime elapsed time in seconds since last update
     */
    void update(float deltaTime);

    /**
     * Returns true if the animation has finished.
     */
    boolean isFinished();

    /**
     * Releases any resources used by the animation.
     */
    void dispose();
}
