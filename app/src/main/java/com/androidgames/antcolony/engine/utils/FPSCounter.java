package com.androidgames.antcolony.engine.utils;

import android.util.Log;

/**
 * Utility class used to measure and log the current Frames Per Second (FPS).
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public final class FPSCounter {

    /**
     * Number of frames counted.
     */
    private static int frames;

    /**
     * Time reference for one second.
     */
    private static long startTime = System.nanoTime();

    private FPSCounter() {
    }

    /**
     * Call this once per frame to count and log FPS every second.
     */
    public static void logFPS() {
        frames++;
        if (System.nanoTime() - startTime > 1000000000L) {
            Log.d("Game", "FPS: " + frames);
            frames = 0;
            startTime = System.nanoTime();
        }
    }
}