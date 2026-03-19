package com.androidgames.antcolony.engine.components.animations;

import com.androidgames.antcolony.engine.components.rendering.SpriteRendererComponent;

/**
 * Animation using a sprite sheet.
 * Represents a single animation.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public class SpriteAnimation implements Animation {

    private SpriteRendererComponent renderer;
    private int startFrameX;
    private int startFrameY;
    private int frameWidth;
    private int frameHeight;
    private int frameCount;
    private float frameDuration;
    private int currentFrameIndex = 1;
    private float elapsedTime = 0f;
    private boolean isPlaying = false;
    private boolean isFinished = false;
    private boolean isLooping = false;

    /**
     * Creates a new sprite animation.
     *
     * @param renderer      the renderer to update with animation frames
     * @param startFrameX   x-coordinate of the first frame in the sprite sheet
     * @param startFrameY   y-coordinate of the first frame in the sprite sheet
     * @param frameWidth    width of each frame
     * @param frameHeight   height of each frame
     * @param frameCount    total number of frames in the animation
     * @param frameDuration duration of each frame in seconds
     */
    public SpriteAnimation(SpriteRendererComponent renderer, int startFrameX, int startFrameY, int frameWidth, int frameHeight, int frameCount, float frameDuration) {
        this.renderer = renderer;
        this.startFrameX = startFrameX;
        this.startFrameY = startFrameY;
        this.frameWidth = frameWidth;
        this.frameHeight = frameHeight;
        this.frameCount = frameCount;
        this.frameDuration = frameDuration;
    }

    @Override
    public void update(float deltaTime) {
        if (!isPlaying || isFinished) return;

        elapsedTime += deltaTime;
        if (elapsedTime >= frameDuration) {
            elapsedTime = 0f;
            currentFrameIndex++;

            if (currentFrameIndex >= frameCount) {
                if (isLooping)
                    currentFrameIndex = 0;
                else {
                    isFinished = true;
                    currentFrameIndex = frameCount - 1;
                }
            }
        }

        if (renderer != null) {
            int frameX = startFrameX + currentFrameIndex * frameWidth;
            int frameY = startFrameY;
            renderer.setSrcPosition(frameX, frameY);
            renderer.setSrcSize(frameWidth, frameHeight);
        }
    }

    @Override
    public void play() {
        isPlaying = true;
        isFinished = false;
        currentFrameIndex = 1;
        elapsedTime = 0f;
    }

    @Override
    public void stop() {
        isPlaying = false;
        currentFrameIndex = 0;
        elapsedTime = 0f;

        // Reset the first frame of the animation
        if (renderer != null) {
            renderer.setSrcPosition(startFrameX, startFrameY);
            renderer.setSrcSize(frameWidth, frameHeight);
        }
    }

    @Override
    public boolean isFinished() {
        return isFinished;
    }

    @Override
    public void dispose() {
        renderer = null;
    }

    public void setRenderer(SpriteRendererComponent renderer) {
        this.renderer = renderer;
    }

    public void setFrameSize(int frameWidth, int frameHeight) {
        this.frameWidth = frameWidth;
        this.frameHeight = frameHeight;
    }

    public void setStartFrame(int startX, int startY) {
        this.startFrameX = startX;
        this.startFrameY = startY;
    }

    public void setFrameCount(int frameCount) {
        this.frameCount = frameCount;
    }

    public void setFrameDuration(float frameDuration) {
        this.frameDuration = frameDuration;
    }

    /**
     * Enables or disables looping.
     */
    public void setLooping(boolean looping) {
        this.isLooping = looping;
    }
}