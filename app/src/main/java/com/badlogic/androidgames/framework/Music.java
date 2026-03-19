package com.badlogic.androidgames.framework;

public interface Music {
    void play();

    void stop();

    void pause();

    void setVolume(float volume);

    boolean isPlaying();

    boolean isStopped();

    boolean isLooping();

    void setLooping(boolean looping);

    void dispose();
}
