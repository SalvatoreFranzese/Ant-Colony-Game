package com.androidgames.antcolony.game.scenes;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;

import com.androidgames.antcolony.engine.Scene;
import com.androidgames.antcolony.engine.components.inputs.UIButtonComponent;
import com.androidgames.antcolony.engine.components.rendering.SpriteRendererComponent;
import com.androidgames.antcolony.engine.components.rendering.TextRendererComponent;
import com.androidgames.antcolony.engine.components.saving.SaveGame;
import com.androidgames.antcolony.engine.entities.GameObject;
import com.androidgames.antcolony.game.Assets;
import com.badlogic.androidgames.framework.Game;
import com.badlogic.androidgames.framework.Graphics;
import com.badlogic.androidgames.framework.Pixmap;
import com.badlogic.androidgames.framework.Sound;

import java.util.ArrayList;

public class MainMenu extends Scene {

    /*
     * =====================
     * CREDITS
     * =====================
     */
    private final ArrayList<GameObject> creditsObjects = new ArrayList<>(9);
    private final float buttonSoundVolume = 0.8f;

    /*
     * =====================
     * BUTTON
     * =====================
     */
    private UIButtonComponent playUIButtonComponent;
    private UIButtonComponent creditsUIButtonComponent;
    private UIButtonComponent exitUIButtonComponent;
    private boolean creditsVisible = false;
    private static final float BUTTON_WIDTH = 196f;
    private static final float BUTTON_HEIGHT = 84f;

    /*
     * =====================
     * SOUND
     * =====================
     */
    private Sound buttonSound;

    /*
     * =====================
     * IMAGE
     * =====================
     */
    private Pixmap backgroundMenu;
    private Pixmap logo;
    private Pixmap emptyButtonNormal;
    private Pixmap emptyButtonHover;
    private Pixmap backgroundCredits;
    private Pixmap soundOnButton;
    private Pixmap soundOffButton;

    /*
     * =====================
     * FONT
     * =====================
     */
    private Typeface gameFont;

    private SaveGame saveGame;

    public MainMenu(Game game) {
        super(game);
    }

    @Override
    public void beginPlay() {
        super.beginPlay();

        saveGame = new SaveGame((Context) game, "game_data");
        gameFont = game.getGraphics().loadFont(Assets.FONT_GAME);
        loadSound();
        loadImages();

        /*
         * BACKGROUND MUSIC
         */

        setBackgroundMusic(Assets.MUSIC_BACKGROUND);
        setBackgroundMusicVolume(1.f);
        setLoopingBackgroundMusic(true);
        setMusicEnabled(saveGame.getBoolean("musicEnabled", true));
        if (isBackgroundMusicEnabled())
            playBackgroundMusic();

        /*
         * BACKGROUND MENU
         */
        SpriteRendererComponent backgroundSprite = createGameObject(game.getGraphics().getWidth() / 2f, game.getGraphics().getHeight() / 2f).addComponent(SpriteRendererComponent.class);
        backgroundSprite.setImage(backgroundMenu);
        backgroundSprite.setPivot(0.5f, 0.5f);
        backgroundSprite.setSize(backgroundMenu.getWidth() * 1.1f, backgroundMenu.getHeight() * 1.1f);
        backgroundSprite.setIsUIElement(true);
        backgroundSprite.setLayer(0);

        /*
         * NAME OF THE GAME
         */
        SpriteRendererComponent logoSprite = createGameObject(game.getGraphics().getWidth() / 2f, game.getGraphics().getHeight() / 2f - 120f).addComponent(SpriteRendererComponent.class);
        logoSprite.setImage(logo);
        logoSprite.setSize(500f, 500f);
        logoSprite.setPivot(0.5f, 0.5f);
        logoSprite.setIsUIElement(true);
        logoSprite.setLayer(1);

        /*
         * RECORD
         */
        float recordX = game.getGraphics().getWidth() - 150f;
        float recordY = 100f;
        showMaxLevelRecord(recordX, recordY);

        /*
         * PLAY BUTTON
         */
        GameObject playButtonGO = createGameObject(game.getGraphics().getWidth() / 2f, game.getGraphics().getHeight() / 2f + 150f);
        TextRendererComponent playTextRender = playButtonGO.addComponent(TextRendererComponent.class);
        playTextRender.setText("PLAY");
        playTextRender.setSize(50);
        playTextRender.setFont(gameFont);
        playTextRender.setBackground(emptyButtonNormal);
        playTextRender.setBackgroundSize(BUTTON_WIDTH, BUTTON_HEIGHT);
        playTextRender.setVerticalAlign(Graphics.VerticalAlign.CENTER);
        playTextRender.setHorizontalAlign(Graphics.HorizontalAlign.CENTER);
        playTextRender.setColor(Color.BLACK);
        playTextRender.setLayer(1);
        playTextRender.setIsUIElement(true);

        playUIButtonComponent = playButtonGO.addComponent(UIButtonComponent.class);
        playUIButtonComponent.setIsTouchable(true);
        playUIButtonComponent.setBounds(playButtonGO.getX() - BUTTON_WIDTH / 2f, playButtonGO.getY() - BUTTON_HEIGHT / 2f, BUTTON_WIDTH, BUTTON_HEIGHT); // Clickable area is the same size as sprite and same position of GameObject, otherwise takes the whole area
        playUIButtonComponent.setOnTouchDown(() -> {
            if (creditsVisible) return;

            buttonSound.play(buttonSoundVolume);
            loadScene(Level.class);
            playTextRender.setBackground(emptyButtonHover);
        });
        playUIButtonComponent.setOnTouchUp(() -> playTextRender.setBackground(emptyButtonNormal));

        /*
         * CREDITS BUTTON
         */
        GameObject creditsButtonGO = createGameObject(game.getGraphics().getWidth() / 2f, game.getGraphics().getHeight() / 2f + 250f);
        TextRendererComponent creditsTextRender = creditsButtonGO.addComponent(TextRendererComponent.class);
        creditsTextRender.setText("CREDITS");
        creditsTextRender.setSize(50);
        creditsTextRender.setFont(gameFont);
        creditsTextRender.setBackground(emptyButtonNormal);
        creditsTextRender.setBackgroundSize(BUTTON_WIDTH, BUTTON_HEIGHT);
        creditsTextRender.setVerticalAlign(Graphics.VerticalAlign.CENTER);
        creditsTextRender.setHorizontalAlign(Graphics.HorizontalAlign.CENTER);
        creditsTextRender.setColor(Color.BLACK);
        creditsTextRender.setLayer(1);
        creditsTextRender.setIsUIElement(true);

        creditsUIButtonComponent = creditsButtonGO.addComponent(UIButtonComponent.class);
        creditsUIButtonComponent.setIsTouchable(true);
        creditsUIButtonComponent.setBounds(creditsButtonGO.getX() - BUTTON_WIDTH / 2f, creditsButtonGO.getY() - BUTTON_HEIGHT / 2f, BUTTON_WIDTH, BUTTON_HEIGHT); // Clickable area is the same size as sprite and same position of GameObject, otherwise takes the whole area
        creditsUIButtonComponent.setOnTouchDown(() -> {
            if (creditsVisible) return;

            buttonSound.play(buttonSoundVolume);
            showCredits();
            creditsTextRender.setBackground(emptyButtonHover);
        });
        creditsUIButtonComponent.setOnTouchUp(() -> creditsTextRender.setBackground(emptyButtonNormal));

        /*
         * EXIT BUTTON
         */
        GameObject exitButtonGO = createGameObject(game.getGraphics().getWidth() / 2f, game.getGraphics().getHeight() / 2f + 350f);
        TextRendererComponent exitTextRender = exitButtonGO.addComponent(TextRendererComponent.class);
        exitTextRender.setText("EXIT");
        exitTextRender.setSize(50);
        exitTextRender.setFont(gameFont);
        exitTextRender.setBackground(getImage(Assets.BUTTON_EMPTY_DEFAULT));
        exitTextRender.setBackgroundSize(BUTTON_WIDTH, BUTTON_HEIGHT);
        exitTextRender.setVerticalAlign(Graphics.VerticalAlign.CENTER);
        exitTextRender.setHorizontalAlign(Graphics.HorizontalAlign.CENTER);
        exitTextRender.setColor(Color.BLACK);
        exitTextRender.setLayer(1);
        exitTextRender.setIsUIElement(true);

        exitUIButtonComponent = exitButtonGO.addComponent(UIButtonComponent.class);
        exitUIButtonComponent.setIsTouchable(true);
        exitUIButtonComponent.setBounds(exitButtonGO.getX() - BUTTON_WIDTH / 2f, exitButtonGO.getY() - BUTTON_HEIGHT / 2f, BUTTON_WIDTH, BUTTON_HEIGHT); // Clickable area is the same size as sprite and same position of GameObject, otherwise takes the whole area
        exitUIButtonComponent.setOnTouchDown(() -> {
            if (creditsVisible) return;

            buttonSound.play(buttonSoundVolume);
            System.exit(0);
            exitTextRender.setBackground(getImage(Assets.BUTTON_EMPTY_DEFAULT_HOVER));
        });
        exitUIButtonComponent.setOnTouchUp(() -> exitTextRender.setBackground(getImage(Assets.BUTTON_EMPTY_DEFAULT)));

        // Music button
        GameObject musicButtonGO = createGameObject(60f, 60f);

        SpriteRendererComponent musicButtonSprite = musicButtonGO.addComponent(SpriteRendererComponent.class);
        musicButtonSprite.setImage(isBackgroundMusicEnabled() ? soundOnButton : soundOffButton);
        musicButtonSprite.setSize(84f, 84f);
        musicButtonSprite.setPivot(0.5f, 0.5f);
        musicButtonSprite.setLayer(100);
        musicButtonSprite.setIsUIElement(true);

        UIButtonComponent musicButton = musicButtonGO.addComponent(UIButtonComponent.class);
        musicButton.setIsTouchable(true);
        musicButton.setBounds(musicButtonGO.getX() - musicButtonSprite.getWidth() / 2f, musicButtonGO.getY() - musicButtonSprite.getHeight() / 2f, musicButtonSprite.getWidth(), musicButtonSprite.getHeight());
        musicButton.setOnTouchDown(() -> {
            buttonSound.play(buttonSoundVolume);
            toggleBackgroundMusic();

            if (isBackgroundMusicEnabled()) {
                playBackgroundMusic();
                musicButtonSprite.setImage(soundOnButton);
            } else {
                pauseBackgroundMusic();
                musicButtonSprite.setImage(soundOffButton);
            }

            saveGame.setBoolean("musicEnabled", isBackgroundMusicEnabled());
        });
    }

    @Override
    public void update(float deltaTime) {
        super.update(deltaTime);

        if (!creditsVisible) {
            playUIButtonComponent.setIsTouchable(true);
            creditsUIButtonComponent.setIsTouchable(true);
            exitUIButtonComponent.setIsTouchable(true);
        }
    }

    private void loadSound() {
        buttonSound = getSound(Assets.AUDIO_BUTTON);
    }

    private void loadImages() {
        backgroundMenu = getImage(Assets.BACKGROUND_MENU);
        logo = getImage(Assets.LOGO);
        emptyButtonNormal = getImage(Assets.BUTTON_EMPTY_DEFAULT);
        emptyButtonHover = getImage(Assets.BUTTON_EMPTY_DEFAULT_HOVER);
        backgroundCredits = getImage(Assets.BACKGROUND_CREDITS);
        soundOnButton = getImage(Assets.BUTTON_SOUND_ON);
        soundOffButton = getImage(Assets.BUTTON_SOUND_OFF);
    }

    private void showCredits() {
        creditsVisible = true;

        playUIButtonComponent.setIsTouchable(false);
        creditsUIButtonComponent.setIsTouchable(false);
        exitUIButtonComponent.setIsTouchable(false);

        float centerX = game.getGraphics().getWidth() / 2f;
        float centerY = game.getGraphics().getHeight() / 2f;
        float lineHeight = 45f;

        // BACKGROUND
        GameObject backgroundGO = createGameObject(centerX, centerY);
        SpriteRendererComponent backgroundSprite = backgroundGO.addComponent(SpriteRendererComponent.class);
        backgroundSprite.setImage(backgroundCredits);
        backgroundSprite.setLayer(2);
        backgroundSprite.setIsUIElement(true);
        backgroundSprite.setPivot(0.5f, 0.5f);
        backgroundSprite.setSize(backgroundCredits.getWidth() * 1.1f, backgroundCredits.getHeight() * 1.1f);
        creditsObjects.add(backgroundGO);

        // TEXT
        createLine("CREDITS", 60, Color.RED, centerX, centerY - lineHeight * 5.5f);
        createLine("PROGRAMMING", 45, Color.RED, centerX, centerY - lineHeight * 3);
        createLine("Salvatore Franzese", 40, Color.BLACK, centerX, centerY - lineHeight * 2);
        createLine("SOUNDS", 45, Color.RED, centerX, centerY);
        createLine("Salvatore Franzese", 40, Color.BLACK, centerX, centerY + lineHeight);
        createLine("ART DESIGN", 45, Color.RED, centerX, centerY + lineHeight * 3);
        createLine("Web - AI", 40, Color.BLACK, centerX, centerY + lineHeight * 4);

        // BACK BUTTON
        GameObject backGO = createGameObject(centerX, centerY + 350f);
        TextRendererComponent backTextRender = backGO.addComponent(TextRendererComponent.class);
        backTextRender.setText("BACK");
        backTextRender.setSize(50);
        backTextRender.setFont(gameFont);
        backTextRender.setBackground(emptyButtonNormal);
        backTextRender.setBackgroundSize(BUTTON_WIDTH, BUTTON_HEIGHT);
        backTextRender.setVerticalAlign(Graphics.VerticalAlign.CENTER);
        backTextRender.setHorizontalAlign(Graphics.HorizontalAlign.CENTER);
        backTextRender.setColor(Color.BLACK);
        backTextRender.setLayer(3);
        backTextRender.setIsUIElement(true);

        UIButtonComponent backButton = backGO.addComponent(UIButtonComponent.class);
        backButton.setIsTouchable(true);
        backButton.setBounds(backGO.getX() - BUTTON_WIDTH / 2f, backGO.getY() - BUTTON_HEIGHT / 2f, BUTTON_WIDTH, BUTTON_HEIGHT);

        backButton.setOnTouchDown(() -> {
            buttonSound.play(buttonSoundVolume);
            hideCredits();
            backTextRender.setBackground(emptyButtonHover);
        });

        backButton.setOnTouchUp(() -> backTextRender.setBackground(emptyButtonNormal));

        creditsObjects.add(backGO);
    }

    private void createLine(String text, int size, int color, float x, float y) {
        GameObject gameObject = createGameObject(x, y);
        TextRendererComponent textRendererComponent = gameObject.addComponent(TextRendererComponent.class);
        textRendererComponent.setText(text);
        textRendererComponent.setSize(size);
        textRendererComponent.setFont(gameFont);
        textRendererComponent.setHorizontalAlign(Graphics.HorizontalAlign.CENTER);
        textRendererComponent.setVerticalAlign(Graphics.VerticalAlign.CENTER);
        textRendererComponent.setColor(color);
        textRendererComponent.setLayer(3);
        textRendererComponent.setIsUIElement(true);

        creditsObjects.add(gameObject);
    }

    private void hideCredits() {
        creditsVisible = false;

        for (GameObject gameObject : creditsObjects) {
            removeGameObject(gameObject);
        }

        creditsObjects.clear();
    }

    private void showMaxLevelRecord(float x, float y) {
        int maxLevelReached = saveGame.getInt("antNestLevel", 0);

        String message = maxLevelReached == 0 ? "No record!" : "Max Level: " + maxLevelReached;

        GameObject panelGO = createGameObject(x + 20f, y + 30f);
        SpriteRendererComponent panelSpriteRendererComponent = panelGO.addComponent(SpriteRendererComponent.class);
        panelSpriteRendererComponent.setImage(getImage(Assets.PANEL_INFO));
        panelSpriteRendererComponent.setSize(376f, 160f);
        panelSpriteRendererComponent.setLayer(1);
        panelSpriteRendererComponent.setPivot(0.5f, 0.5f);
        panelSpriteRendererComponent.setIsUIElement(true);

        GameObject recordTextGO = createGameObject(x, y);
        TextRendererComponent recordTextRendererComponent = recordTextGO.addComponent(TextRendererComponent.class);
        recordTextRendererComponent.setText("RECORD");
        recordTextRendererComponent.setSize(50);
        recordTextRendererComponent.setFont(gameFont);
        recordTextRendererComponent.setHorizontalAlign(Graphics.HorizontalAlign.CENTER);
        recordTextRendererComponent.setVerticalAlign(Graphics.VerticalAlign.CENTER);
        recordTextRendererComponent.setColor(Color.YELLOW);
        recordTextRendererComponent.setLayer(2);
        recordTextRendererComponent.setIsUIElement(true);

        GameObject maxLevelGO = createGameObject(x, y + 60f);
        TextRendererComponent maxLevelTextRendererComponent = maxLevelGO.addComponent(TextRendererComponent.class);
        maxLevelTextRendererComponent.setText(message);
        maxLevelTextRendererComponent.setSize(40);
        maxLevelTextRendererComponent.setFont(gameFont);
        maxLevelTextRendererComponent.setHorizontalAlign(Graphics.HorizontalAlign.CENTER);
        maxLevelTextRendererComponent.setVerticalAlign(Graphics.VerticalAlign.CENTER);
        maxLevelTextRendererComponent.setColor(Color.WHITE);
        maxLevelTextRendererComponent.setLayer(2);
        maxLevelTextRendererComponent.setIsUIElement(true);
    }
}