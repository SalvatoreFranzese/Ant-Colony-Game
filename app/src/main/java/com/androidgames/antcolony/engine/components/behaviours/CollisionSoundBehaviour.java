package com.androidgames.antcolony.engine.components.behaviours;

import com.androidgames.antcolony.engine.components.physics.RigidBody;
import com.badlogic.androidgames.framework.Sound;

/**
 * Plays a sound when the GameObject collides with another GameObject.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public final class CollisionSoundBehaviour extends BehaviourComponent {

    /**
     * Sound to play on collision.
     */
    private Sound collisionSound;

    /**
     * Volume of the sound (0.0 to 1.0).
     */
    private float volume = 1;

    @Override
    public void onBeginOverlap(RigidBody other) {
        if (collisionSound != null)
            collisionSound.play(volume);
    }

    /**
     * Sets the sound to play on collision.
     *
     * @param collisionSound the sound object
     */
    public void setCollisionSound(Sound collisionSound) {
        this.collisionSound = collisionSound;
    }

    /**
     * Sets the volume of the collision sound.
     *
     * @param volume value between 0.0 and 1.0
     */
    public void setVolume(float volume) {
        this.volume = Math.max(0f, Math.min(1.f, volume));
    }

    @Override
    public void onRemove() {
        super.onRemove();

        collisionSound = null;
        volume = 1;
    }
}
