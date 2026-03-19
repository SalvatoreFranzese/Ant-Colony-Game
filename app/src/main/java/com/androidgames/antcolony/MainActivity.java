package com.androidgames.antcolony;

import android.os.Bundle;

import com.androidgames.antcolony.game.scenes.MainMenu;
import com.badlogic.androidgames.framework.Screen;
import com.badlogic.androidgames.framework.impl.AndroidGame;

public class MainActivity extends AndroidGame {

    @Override
    public void onCreate(Bundle savedInstanceState) {
        System.loadLibrary("liquidfun");
        System.loadLibrary("liquidfun_jni");

        super.onCreate(savedInstanceState);
    }

    @Override
    protected int getWidth() {
        return 1600;
    }

    @Override
    protected int getHeight() {
        return 900;
    }

    @Override
    public Screen getStartScreen() {
        return new MainMenu(this);
    }
}
