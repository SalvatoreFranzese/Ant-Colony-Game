package com.androidgames.antcolony.engine.components.animations;

import java.util.HashMap;
import java.util.Map;

/**
 * Component that manages multiple animations for a GameObject.
 * Allows selecting, playing, stopping, and updating the current animation.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public class AnimationControllerComponent extends AnimationComponent {

    /**
     * Map of animations associated with this GameObject.
     */
    private final Map<String, SpriteAnimation> animations = new HashMap<>();

    /**
     * Currently active animation.
     */
    private SpriteAnimation currentAnimation;

    @Override
    public void update(float deltaTime) {
        if (currentAnimation != null)
            currentAnimation.update(deltaTime);
    }

    @Override
    public void play() {
        if (currentAnimation != null)
            currentAnimation.play();
    }

    @Override
    public void stop() {
        if (currentAnimation != null)
            currentAnimation.stop();
    }

    @Override
    public boolean isFinished() {
        return currentAnimation != null && currentAnimation.isFinished();
    }

    /**
     * Adds a new animation with a given name.
     *
     * @param name      the name of the animation
     * @param animation the animation to add
     */
    public void addAnimation(String name, SpriteAnimation animation) {
        animations.put(name, animation);
    }

    /**
     * Selects the animation to play by name.
     * Stops the previous animation if one was playing.
     *
     * @param name the name of the animation to select
     */
    public void selectAnimation(String name) {
        if (!animations.containsKey(name)) return;

        if (currentAnimation != null)
            currentAnimation.stop();

        currentAnimation = animations.get(name);
    }

    /**
     * Clears all animations and releases their resources.
     */
    public void clear() {
        if (!animations.isEmpty()) {
            for (SpriteAnimation animation : animations.values())
                animation.dispose();

            animations.clear();
        }
        currentAnimation = null;
    }
}
