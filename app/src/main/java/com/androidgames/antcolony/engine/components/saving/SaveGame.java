package com.androidgames.antcolony.engine.components.saving;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * Simple helper class to save and load game data
 * using SharedPreferences.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public class SaveGame {

    /**
     * SharedPreferences instance used to store data
     */
    private final SharedPreferences sharedPreferences;

    /**
     * Creates a SaveGame object.
     *
     * @param context application context
     * @param name    preferences file name
     */
    public SaveGame(Context context, String name) {
        sharedPreferences = context.getSharedPreferences(name, Context.MODE_PRIVATE);
    }

    /**
     * Gets a boolean value.
     */
    public boolean getBoolean(String key, boolean defaultValue) {
        return sharedPreferences.getBoolean(key, defaultValue);
    }

    /**
     * Saves a boolean value.
     */
    public void setBoolean(String key, boolean value) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean(key, value);
        editor.apply();
    }

    /**
     * Gets an int value.
     */
    public int getInt(String key, int defaultValue) {
        return sharedPreferences.getInt(key, defaultValue);
    }

    /**
     * Saves an int value.
     */
    public void setInt(String key, int value) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putInt(key, value);
        editor.apply();
    }

    /**
     * Gets a float value.
     */
    public float getFloat(String key, float defaultValue) {
        return sharedPreferences.getFloat(key, defaultValue);
    }

    /**
     * Saves a float value.
     */
    public void setFloat(String key, float value) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putFloat(key, value);
        editor.apply();
    }

    /**
     * Removes a saved value.
     */
    public void remove(String key) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.remove(key);
        editor.apply();
    }

    /**
     * Removes all saved values.
     */
    public void clear() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        editor.apply();
    }
}
