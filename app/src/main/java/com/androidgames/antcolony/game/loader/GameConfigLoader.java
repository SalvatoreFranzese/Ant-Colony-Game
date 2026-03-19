package com.androidgames.antcolony.game.loader;

import android.content.Context;

import com.google.gson.Gson;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;

/**
 * Utility class responsible for loading the GameConfig
 * from a JSON configuration file located in the application's assets.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public final class GameConfigLoader {

    private static final Gson GSON = new Gson();

    private GameConfigLoader() {
    }

    /**
     * Loads a GameConfig object from a JSON file stored
     * in the application's assets directory.
     *
     * @param context  the Android context used to access application assets
     * @param fileName the name of the JSON configuration file located in the assets folder
     * @return a populated GameConfig object, or {@code null} if an error occurs
     */
    public static GameConfig loadConfig(Context context, String fileName) {
        try (InputStream inputStream = context.getAssets().open(fileName);
             Reader reader = new InputStreamReader(inputStream, StandardCharsets.UTF_8)) {

            return GSON.fromJson(reader, GameConfig.class);

        } catch (IOException e) {
            throw new RuntimeException("Failed to load game configuration: " + fileName, e);
        }
    }
}
