package com.androidgames.antcolony.engine.utils;

/**
 * Utility class for converting touch coordinates.
 * Provides methods to map screen coordinates to world coordinates.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public final class TouchUtils {

    private TouchUtils() {
    }

    /**
     * Converts screen touch coordinates to world coordinates.
     *
     * @param touchX       touch X on screen (pixels)
     * @param touchY       touch Y on screen (pixels)
     * @param screenWidth  screen width in pixels
     * @param screenHeight screen height in pixels
     * @param worldWidth   world width in game units
     * @param worldHeight  world height in game units
     * @return array containing {worldX, worldY}
     */
    public static float[] screenToWorld(float touchX, float touchY, float screenWidth, float screenHeight, float worldWidth, float worldHeight) {
        float worldX = touchX / screenWidth * worldWidth;
        float worldY = (screenHeight - touchY) / screenHeight * worldHeight;
        return new float[]{worldX, worldY};
    }

    /**
     * Converts screen touch coordinates to world coordinates,
     * taking camera position and zoom into account.
     *
     * @param touchX       touch X on screen (pixels)
     * @param touchY       touch Y on screen (pixels)
     * @param screenWidth  screen width in pixels
     * @param screenHeight screen height in pixels
     * @param cameraX      camera X position in world
     * @param cameraY      camera Y position in world
     * @param zoom         camera zoom factor
     * @return array containing {worldX, worldY}
     */
    public static float[] screenToWorldWithZoom(float touchX, float touchY, float screenWidth, float screenHeight, float cameraX, float cameraY, float zoom) {
        // Calculate offset from screen center
        float offsetX = touchX - screenWidth / 2f;
        float offsetY = touchY - screenHeight / 2f;

        // Adjust offset based on zoom
        float worldOffsetX = offsetX / zoom;
        float worldOffsetY = offsetY / zoom;

        // Add camera position to get final world coordinates
        float worldX = cameraX + worldOffsetX;
        float worldY = cameraY + worldOffsetY;

        return new float[]{worldX, worldY};
    }
}
