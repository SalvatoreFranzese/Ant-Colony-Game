package com.androidgames.antcolony.game.scenes;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;

import com.androidgames.antcolony.engine.Scene;
import com.androidgames.antcolony.engine.components.animations.AnimationControllerComponent;
import com.androidgames.antcolony.engine.components.animations.SpriteAnimation;
import com.androidgames.antcolony.engine.components.inputs.UIButtonComponent;
import com.androidgames.antcolony.engine.components.inputs.WorldTouchComponent;
import com.androidgames.antcolony.engine.components.physics.ParticleSystemComponent;
import com.androidgames.antcolony.engine.components.physics.RigidBody;
import com.androidgames.antcolony.engine.components.physics.colliders.BoxCollider;
import com.androidgames.antcolony.engine.components.physics.colliders.TriangleCollider;
import com.androidgames.antcolony.engine.components.rendering.ParticleSystemRendererComponent;
import com.androidgames.antcolony.engine.components.rendering.SpriteRendererComponent;
import com.androidgames.antcolony.engine.components.rendering.TextRendererComponent;
import com.androidgames.antcolony.engine.components.saving.SaveGame;
import com.androidgames.antcolony.engine.entities.GameObject;
import com.androidgames.antcolony.engine.enums.BodyType;
import com.androidgames.antcolony.engine.fsm.FiniteStateMachine;
import com.androidgames.antcolony.engine.fsm.interfaces.Action;
import com.androidgames.antcolony.game.Assets;
import com.androidgames.antcolony.game.GameManager;
import com.androidgames.antcolony.game.ant.components.AntDestroyOnCollisionComponent;
import com.androidgames.antcolony.game.ant.components.AntMemoryComponent;
import com.androidgames.antcolony.game.ant.fsm.states.WanderState;
import com.androidgames.antcolony.game.food.FoodType;
import com.androidgames.antcolony.game.loader.GameConfig;
import com.androidgames.antcolony.game.loader.GameConfigLoader;
import com.badlogic.androidgames.framework.Game;
import com.badlogic.androidgames.framework.Graphics;
import com.badlogic.androidgames.framework.Pixmap;
import com.badlogic.androidgames.framework.Sound;
import com.google.fpl.liquidfun.Vec2;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Represents the main gameplay scene of the game where the player manages an ant colony.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public class Level extends Scene {

    /*
     * =====================
     * SCREEN SIZE
     * =====================
     */

    int screenWidth;
    int screenHeight;

    /*
     * =====================
     * RAINING
     * =====================
     */

    private ParticleSystemComponent rainParticleSystem;
    private float rainParticleSpawnTimer;
    private float rainStartTimer;
    private float rainDurationTimer;

    /*
     * =====================
     * ANTS DATA
     * =====================
     */

    private final ArrayList<GameObject> ants = new ArrayList<>(50);
    private final ArrayList<AntMemoryComponent> antMemoryComponents = new ArrayList<>(50);
    private final ArrayList<FiniteStateMachine> antFSMs = new ArrayList<>(50);
    private final ArrayList<Action> antActions = new ArrayList<>(5);
    private final Random random = new Random();
    private final float buttonSoundVolume = 0.8f;

    /*
     * =====================
     * TEXT UI
     * =====================
     */

    private TextRendererComponent timerUIText;
    private TextRendererComponent foodCountUIText;
    private TextRendererComponent antCountUIText;
    private TextRendererComponent antNestLevelUIText;
    private TextRendererComponent addAntsCostUIText;
    private TextRendererComponent antBoostCostUIText;

    /*
     * =====================
     * FOODS DATA
     * =====================
     */

    private ArrayList<FoodType> foodTypes = new ArrayList<>(5);
    private float spawnFoodTimer = 0f;
    private float spawnBarrelTimer = 0f;

    /*
     * =====================
     * SOUND
     * =====================
     */

    private Sound buttonSound;
    private Sound antDeathSound;
    private Sound gameOverSound;

    /*
     * =====================
     * CAMERA ZOOM SETTINGS
     * =====================
     */

    private UIButtonComponent zoomInUIButton;
    private SpriteRendererComponent zoomInButtonSprite;
    private UIButtonComponent zoomOutUIButton;
    private SpriteRendererComponent zoomOutButtonSprite;
    private float zoom = 1.5f;
    private static final float ZOOM_STEP = 0.1f;
    private static final float ZOOM_MIN = 1.1f;
    private static final float ZOOM_MAX = 2f;
    private static final float MAX_CAMERA_SPEED = 8e6f;

    /*
     * =====================
     * CONTROLLER
     * =====================
     */

    private GameObject controllerGO;
    private UIButtonComponent arrowLeftButton;
    private UIButtonComponent arrowRightButton;
    private UIButtonComponent arrowUpButton;
    private UIButtonComponent arrowDownButton;
    private SpriteRendererComponent arrowLeftSprite;
    private SpriteRendererComponent arrowRightSprite;
    private SpriteRendererComponent arrowUpSprite;
    private SpriteRendererComponent arrowDownSprite;

    /*
     * =====================
     * LEVEL STATE
     * =====================
     */

    private int nextLevelThreshold = 10;
    private boolean isAntBoostActive = false;
    private float antBoostElapsedTime = 0f;
    private boolean menuPauseIsShown = false;

    /*
     * =====================
     * POP UP
     * =====================
     */

    private boolean isPopupActive = false;
    private boolean isPopupFadingOut = false;
    private float popupAlpha = 0f;
    private float popupElapsedTimer = 0;
    private GameObject popupGO;
    private TextRendererComponent popupUIText;
    private static final float POPUP_FADE_DURATION = 0.3f;
    private static final float POPUP_DISPLAY_DURATION = 2f;

    /*
     * =====================
     * IMAGES
     * =====================
     */

    private Pixmap backgroundLevel;
    private Pixmap backgroundShadowOverlay80;
    private Pixmap panelTextBackground;
    private Pixmap panelTimerBackground;
    private Pixmap panelFoodCountBackground;
    private Pixmap panelAntCountBackground;
    private Pixmap arrowLeftNormal;
    private Pixmap arrowLeftHover;
    private Pixmap arrowRightNormal;
    private Pixmap arrowRightHover;
    private Pixmap arrowDownNormal;
    private Pixmap arrowDownHover;
    private Pixmap arrowUpNormal;
    private Pixmap arrowUpHover;
    private Pixmap zoomInButton;
    private Pixmap zoomOutButton;
    private Pixmap antNestSprite;
    private Pixmap fruitSprite;
    private Pixmap addAntsButtonNormal;
    private Pixmap addAntsButtonHover;
    private Pixmap redCircleIcon;
    private Pixmap antBoostButtonNormal;
    private Pixmap antBoostButtonHover;
    private Pixmap pauseButtonNormal;
    private Pixmap pauseButtonHover;
    private Pixmap antSprite;
    private Pixmap toxicBarrelSprite;
    private Pixmap repeatButton;
    private Pixmap homeButton;
    private Pixmap soundOnButton;
    private Pixmap soundOffButton;
    private Pixmap emptyButton;

    /*
     * =====================
     * FONT
     * =====================
     */
    private Typeface gameFont;

    /*
     * =====================
     * TUTORIAL
     * =====================
     */
    private boolean isTutorialActive = true;
    private boolean hasSeenTutorial = false;
    private int stepIndex = 0;
    private TextRendererComponent tutorialText;
    private SpriteRendererComponent tutorialImage;
    private GameObject imageGO;
    private GameObject fullScreenButtonGO;
    private Pixmap tutorialStep0;
    private Pixmap tutorialStep1;
    private Pixmap tutorialStep2;
    private Pixmap tutorialStep3;
    private Pixmap tutorialStep4;
    private Pixmap tutorialStep5;
    private Pixmap tutorialStep6;
    private final List<Pixmap> tutorialImages = new ArrayList<>(8);
    private final List<String> tutorialTexts = new ArrayList<>(8);

    /*
     * =====================
     * SAVE GAME
     * =====================
     */
    private SaveGame saveGame;

    /*
     * =====================
     * SPAWN AREA SETTINGS
     * =====================
     */
    float mapWidth;
    float mapHeight;
    float spawnWidth;
    float spawnHeight;
    float minX;
    float maxX;
    float minY;
    float maxY;

    public Level(Game game) {
        super(game);
    }

    @Override
    public void beginPlay() {
        super.beginPlay();

        GameManager.getInstance().setCurrentLevel(this);
        GameManager.getInstance().resetLevel();

        saveGame = new SaveGame((Context) game, "game_data");

        loadGameData((Context) game, "configs/level.json");
        gameFont = game.getGraphics().loadFont(Assets.FONT_GAME);
        loadSounds();
        loadImages();

        screenWidth = game.getGraphics().getWidth();
        screenHeight = game.getGraphics().getHeight();

        /*
         * DISABLE GRAVITY
         */

        setGravity(0f, 0f);

        /*
         * CENTERED SPAWN AREA SETTINGS
         */

        mapWidth = backgroundLevel.getWidth();
        mapHeight = backgroundLevel.getHeight();

        spawnWidth = mapWidth * 0.7f;
        spawnHeight = mapHeight * 0.6f;

        minX = mapWidth / 2f - spawnWidth / 2f;
        maxX = mapWidth / 2f + spawnWidth / 2f;
        minY = mapHeight / 2f - spawnHeight / 2f;
        maxY = mapHeight / 2f + spawnHeight / 2f;

        /*
         * TUTORIAL
         */

        isTutorialActive = saveGame.getBoolean("isTutorialActive", true);
        hasSeenTutorial = saveGame.getBoolean("hasSeenTutorial", false);
        if (!hasSeenTutorial)
            tutorial();

        /*
         * TIMER UI
         */

        timerUIText = createGameObject(screenWidth / 2f, 60f).addComponent(TextRendererComponent.class);
        timerUIText.setFont(gameFont);
        timerUIText.setText(GameManager.getInstance().getFormattedTimer());
        timerUIText.setSize(50);
        timerUIText.setVerticalAlign(Graphics.VerticalAlign.CENTER);
        timerUIText.setHorizontalAlign(Graphics.HorizontalAlign.CENTER);
        timerUIText.setLayer(0);
        timerUIText.setBackground(panelTimerBackground);
        timerUIText.setBackgroundSize(226f, 140f);
        timerUIText.setIsUIElement(true);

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
         * LEVEL BACKGROUND
         */

        GameObject backgroundGO = createGameObject();

        SpriteRendererComponent backgroundRenderer = backgroundGO.addComponent(SpriteRendererComponent.class);
        backgroundRenderer.setImage(backgroundLevel);
        backgroundRenderer.setSize(mapWidth, mapHeight);
        backgroundRenderer.setLayer(-1);

        // Create invisible world boundaries for physics collisions
        createWorldBorders(mapWidth, mapHeight, 1f);

        /*
         * CAMERA SETUP
         */

        cameraComponent.setBounds(0, backgroundLevel.getWidth(), 0, backgroundLevel.getHeight());
        cameraComponent.setCameraLag(1f);
        cameraComponent.setZoom(zoom);

        /*
         * FRUIT COUNTER UI
         */

        foodCountUIText = createGameObject(screenWidth - 100f, 100f).addComponent(TextRendererComponent.class);
        foodCountUIText.setFont(gameFont);
        foodCountUIText.setText(String.valueOf(GameManager.getInstance().getCollectedFoodCount()));
        foodCountUIText.setSize(50);
        foodCountUIText.setVerticalAlign(Graphics.VerticalAlign.CENTER);
        foodCountUIText.setHorizontalAlign(Graphics.HorizontalAlign.CENTER);
        foodCountUIText.setLayer(0);
        foodCountUIText.setBackground(panelFoodCountBackground);
        foodCountUIText.setBackgroundSize(326f, 110f);
        foodCountUIText.setIsUIElement(true);

        /*
         * ANT COUNTER UI
         */

        antCountUIText = createGameObject(screenWidth - 100f, 220f).addComponent(TextRendererComponent.class);
        antCountUIText.setFont(gameFont);
        antCountUIText.setText(String.valueOf(getNumberOfAnts()));
        antCountUIText.setSize(50);
        antCountUIText.setVerticalAlign(Graphics.VerticalAlign.CENTER);
        antCountUIText.setHorizontalAlign(Graphics.HorizontalAlign.CENTER);
        antCountUIText.setLayer(0);
        antCountUIText.setBackground(panelAntCountBackground);
        antCountUIText.setBackgroundSize(326f, 110f);
        antCountUIText.setIsUIElement(true);

        /*
         * CONTROLLER
         */

        controllerGO = createGameObject(backgroundRenderer.getWidth() / 2f, backgroundRenderer.getHeight() / 2f);

        // CameraComponent attachment to controllerGO
        cameraComponent.setTarget(controllerGO);

        // Add a physics body to enable movement via velocity
        RigidBody controllerRigidBody = controllerGO.addComponent(RigidBody.class);
        controllerRigidBody.setType(BodyType.DYNAMIC);

        /*
         * ARROW BUTTONS (MOVEMENT CONTROLS)
         */

        // Base positions
        float baseX = screenWidth * 0.12f; // Distance from left
        float baseY = screenHeight * 0.7f; // Distance from up
        float spacing = 100f; // Distance between arrows

        // Left arrow button
        GameObject arrowLeftButtonGO = createGameObject(baseX, baseY);

        arrowLeftSprite = arrowLeftButtonGO.addComponent(SpriteRendererComponent.class);
        arrowLeftSprite.setImage(arrowLeftNormal);
        arrowLeftSprite.setSize(100f, 100f);
        arrowLeftSprite.setLayer(0);
        arrowLeftSprite.setIsUIElement(true);

        arrowLeftButton = arrowLeftButtonGO.addComponent(UIButtonComponent.class);
        arrowLeftButton.setIsTouchable(true);
        arrowLeftButton.setBounds(arrowLeftButtonGO.getX(), arrowLeftButtonGO.getY(), arrowLeftSprite.getWidth(), arrowLeftSprite.getHeight()); // Clickable area is the same size as sprite and same position of GameObject, otherwise takes the whole area
        arrowLeftButton.setOnTouchDown(() -> {
            if (isTutorialActive || isPaused()) return;

            buttonSound.play(buttonSoundVolume);

            controllerRigidBody.setLinearVelocity(new Vec2(-MAX_CAMERA_SPEED, controllerRigidBody.getLinearVelocityY()));

            arrowLeftSprite.setImage(arrowLeftHover);
        });
        arrowLeftButton.setOnTouchUp(() -> {
            controllerRigidBody.setLinearVelocity(new Vec2(0f, controllerRigidBody.getLinearVelocityY()));
            arrowLeftSprite.setImage(arrowLeftNormal);
        });

        // Right arrow button
        GameObject arrowRightButtonGO = createGameObject(baseX + spacing * 2, baseY);

        arrowRightSprite = arrowRightButtonGO.addComponent(SpriteRendererComponent.class);
        arrowRightSprite.setImage(arrowRightNormal);
        arrowRightSprite.setSize(100f, 100f);
        arrowRightSprite.setLayer(0);
        arrowRightSprite.setIsUIElement(true);

        arrowRightButton = arrowRightButtonGO.addComponent(UIButtonComponent.class);
        arrowRightButton.setIsTouchable(true);
        arrowRightButton.setBounds(arrowRightButtonGO.getX(), arrowRightButtonGO.getY(), arrowRightSprite.getWidth(), arrowRightSprite.getHeight());
        arrowRightButton.setOnTouchDown(() -> {
            if (isTutorialActive || isPaused()) return;

            buttonSound.play(buttonSoundVolume);

            controllerRigidBody.setLinearVelocity(new Vec2(MAX_CAMERA_SPEED, controllerRigidBody.getLinearVelocityY()));

            arrowRightSprite.setImage(arrowRightHover);
        });
        arrowRightButton.setOnTouchUp(() -> {
            if (isTutorialActive || isPaused()) return;

            controllerRigidBody.setLinearVelocity(new Vec2(0f, controllerRigidBody.getLinearVelocityY()));
            arrowRightSprite.setImage(arrowRightNormal);
        });

        // Up arrow button
        GameObject arrowUpButtonGO = createGameObject(baseX + spacing, baseY - spacing);

        arrowUpSprite = arrowUpButtonGO.addComponent(SpriteRendererComponent.class);
        arrowUpSprite.setImage(arrowUpNormal);
        arrowUpSprite.setSize(100f, 100f);
        arrowUpSprite.setLayer(0);
        arrowUpSprite.setIsUIElement(true);

        arrowUpButton = arrowUpButtonGO.addComponent(UIButtonComponent.class);
        arrowUpButton.setIsTouchable(true);
        arrowUpButton.setBounds(arrowUpButtonGO.getX(), arrowUpButtonGO.getY(), arrowUpSprite.getWidth(), arrowUpSprite.getHeight());
        arrowUpButton.setOnTouchDown(() -> {
            if (isTutorialActive || isPaused()) return;

            buttonSound.play(buttonSoundVolume);

            controllerRigidBody.setLinearVelocity(new Vec2(controllerRigidBody.getLinearVelocityX(), -MAX_CAMERA_SPEED));

            arrowUpSprite.setImage(arrowUpHover);
        });
        arrowUpButton.setOnTouchUp(() -> {
            if (isTutorialActive || isPaused()) return;

            controllerRigidBody.setLinearVelocity(new Vec2(controllerRigidBody.getLinearVelocityX(), 0f));
            arrowUpSprite.setImage(arrowUpNormal);
        });

        // Down arrow button
        GameObject arrowDownButtonGO = createGameObject(baseX + spacing, baseY + spacing);

        arrowDownSprite = arrowDownButtonGO.addComponent(SpriteRendererComponent.class);
        arrowDownSprite.setImage(arrowDownNormal);
        arrowDownSprite.setSize(100f, 100f);
        arrowDownSprite.setLayer(0);
        arrowDownSprite.setIsUIElement(true);

        arrowDownButton = arrowDownButtonGO.addComponent(UIButtonComponent.class);
        arrowDownButton.setIsTouchable(true);
        arrowDownButton.setBounds(arrowDownButtonGO.getX(), arrowDownButtonGO.getY(), arrowDownSprite.getWidth(), arrowDownSprite.getHeight());
        arrowDownButton.setOnTouchDown(() -> {
            if (isTutorialActive || isPaused()) return;

            buttonSound.play(buttonSoundVolume);

            controllerRigidBody.setLinearVelocity(new Vec2(controllerRigidBody.getLinearVelocityX(), MAX_CAMERA_SPEED));

            arrowDownSprite.setImage(arrowDownHover);
        });
        arrowDownButton.setOnTouchUp(() -> {
            if (isTutorialActive || isPaused()) return;

            controllerRigidBody.setLinearVelocity(new Vec2(controllerRigidBody.getLinearVelocityX(), 0f));
            arrowDownSprite.setImage(arrowDownNormal);
        });

        /*
         * ZOOM BUTTONS
         */

        GameObject zoomInButtonGO = createGameObject(10, 105);

        zoomInButtonSprite = zoomInButtonGO.addComponent(SpriteRendererComponent.class);
        zoomInButtonSprite.setImage(zoomInButton);
        zoomInButtonSprite.setSize(84, 84);
        zoomInButtonSprite.setLayer(0);
        zoomInButtonSprite.setIsUIElement(true);

        zoomInUIButton = zoomInButtonGO.addComponent(UIButtonComponent.class);
        zoomInUIButton.setIsTouchable(true);
        zoomInUIButton.setBounds(zoomInButtonGO.getX(), zoomInButtonGO.getY(), zoomInButtonSprite.getWidth(), zoomInButtonSprite.getHeight());
        zoomInUIButton.setOnTouchDown(() -> {
            if (isTutorialActive || isPaused()) return;

            buttonSound.play(buttonSoundVolume);

            if (zoom < ZOOM_MAX) {
                zoom += ZOOM_STEP;

                if (zoom > ZOOM_MAX)
                    zoom = ZOOM_MAX;

                cameraComponent.setZoom(zoom);
            }
        });

        GameObject zoomOutButtonGO = createGameObject(10, 200);

        zoomOutButtonSprite = zoomOutButtonGO.addComponent(SpriteRendererComponent.class);
        zoomOutButtonSprite.setImage(zoomOutButton);
        zoomOutButtonSprite.setSize(84, 84);
        zoomOutButtonSprite.setLayer(0);
        zoomOutButtonSprite.setIsUIElement(true);

        zoomOutUIButton = zoomOutButtonGO.addComponent(UIButtonComponent.class);
        zoomOutUIButton.setIsTouchable(true);
        zoomOutUIButton.setBounds(zoomOutButtonGO.getX(), zoomOutButtonGO.getY(), zoomOutButtonSprite.getWidth(), zoomOutButtonSprite.getHeight());
        zoomOutUIButton.setOnTouchDown(() -> {
            if (isTutorialActive || isPaused()) return;

            buttonSound.play(buttonSoundVolume);

            if (zoom > ZOOM_MIN) {
                zoom -= ZOOM_STEP;

                if (zoom < ZOOM_MIN)
                    zoom = ZOOM_MIN;

                cameraComponent.setZoom(zoom);
            }
        });

        /*
         * ANT NEST CREATION
         */

        GameObject antNestGO = createGameObject(backgroundRenderer.getWidth() / 2f, backgroundRenderer.getHeight() / 2f);

        SpriteRendererComponent antNestSpriteRendererComponent = antNestGO.addComponent(SpriteRendererComponent.class);
        antNestSpriteRendererComponent.setImage(this.antNestSprite);
        antNestSpriteRendererComponent.setPivot(0.5f, 0.5f);
        antNestSpriteRendererComponent.setSrcSize(this.antNestSprite.getWidth(), this.antNestSprite.getHeight());

        float antNestWidth = 150f;
        float antNestHeight = antNestWidth * ((float) this.antNestSprite.getHeight() / this.antNestSprite.getWidth());
        antNestSpriteRendererComponent.setSize(antNestWidth, antNestHeight);
        antNestSpriteRendererComponent.setLayer(0);

        RigidBody antNestRigidBody = antNestGO.addComponent(RigidBody.class);
        antNestRigidBody.setType(BodyType.STATIC);

        float halfWidth = antNestWidth / 2f;
        float halfHeight = antNestHeight / 2f;

        TriangleCollider antNestCollider = antNestRigidBody.addCollider(
                TriangleCollider.create(
                        0f, -halfHeight,                         // Vertex at the top
                        halfWidth * 0.4f, halfHeight - 20f,    // Vertex at the right
                        -halfWidth * 0.4f, halfHeight - 20f                 // Vertex at the left
                )
        );
        antNestCollider.setIsSensor(true); // Detects overlaps but does not block movement

        GameObject levelAntNextGameObject = createGameObject(backgroundRenderer.getWidth() / 2f, backgroundRenderer.getHeight() / 2f - 50f);
        antNestLevelUIText = levelAntNextGameObject.addComponent(TextRendererComponent.class);
        antNestLevelUIText.setText("Level: " + GameManager.getInstance().getAntNestLevel());
        antNestLevelUIText.setFont(gameFont);
        antNestLevelUIText.setVerticalAlign(Graphics.VerticalAlign.CENTER);
        antNestLevelUIText.setHorizontalAlign(Graphics.HorizontalAlign.CENTER);
        antNestLevelUIText.setColor(Color.WHITE);
        antNestLevelUIText.setLayer(10);

        /*
         * INITIAL ANT CREATION
         */

        createAnts(antNestGO, GameManager.getInstance().getStartingAnts());
        GameManager.getInstance().registerAntNest(antNestGO);

        /*
         * FOOD SPAWN RANDOMLY
         */

        int tileW = fruitSprite.getWidth() / Assets.SPRITE_FRUIT_COLS;
        int tileH = fruitSprite.getHeight() / Assets.SPRITE_FRUIT_ROWS;

        foodTypes = new ArrayList<>(List.of(
                new FoodType(0, 0),                  // Apple
                new FoodType(tileW, tileH),                     // Banana
                new FoodType(0, tileH * 2),           // Watermelon
                new FoodType(tileW, 0),                    // Orange
                new FoodType(tileW * 3, 0)            // Grape
        ));

        spawnRandomFood(GameManager.getInstance().getStartingFood(), minX, maxX, minY, maxY);

        /*
         * PLAYER ACTION UI BUTTONS
         */

        float buttonWidth = 186f;
        float buttonHeight = 186f;

        float margin = 0.05f * screenWidth;
        float x = screenWidth - buttonWidth / 2f - margin;
        float y = screenHeight - buttonHeight / 2f - margin;

        GameObject addAntsButtonGO = createGameObject(x, y);

        TextRendererComponent addAntsButtonText = addAntsButtonGO.addComponent(TextRendererComponent.class);
        addAntsButtonText.setText("x5");
        addAntsButtonText.setFont(gameFont);
        addAntsButtonText.setSize(40);
        addAntsButtonText.setBackground(addAntsButtonNormal);
        addAntsButtonText.setBackgroundSize(buttonWidth, buttonHeight);
        addAntsButtonText.setVerticalAlign(Graphics.VerticalAlign.BOTTOM);
        addAntsButtonText.setHorizontalAlign(Graphics.HorizontalAlign.CENTER);
        addAntsButtonText.setColor(Color.BLACK);
        addAntsButtonText.setLayer(0);
        addAntsButtonText.setIsUIElement(true);

        UIButtonComponent addAntsUIButtonComponent = addAntsButtonGO.addComponent(UIButtonComponent.class);
        addAntsUIButtonComponent.setIsTouchable(true);
        addAntsUIButtonComponent.setBounds(addAntsButtonGO.getX() - buttonWidth / 2f, addAntsButtonGO.getY() - buttonHeight / 2f, buttonWidth, buttonHeight);
        addAntsUIButtonComponent.setOnTouchDown(() -> {
            if (isTutorialActive || isPaused()) return;

            buttonSound.play(buttonSoundVolume);

            if (GameManager.getInstance().getCollectedFoodCount() >= GameManager.getInstance().getFoodCostForAddingAnts()) {
                GameManager.getInstance().decreaseCollectedFoodCount(GameManager.getInstance().getFoodCostForAddingAnts());
                createAnts(antNestGO, 5);
            } else {
                showPopup("Need " + GameManager.getInstance().getFoodCostForAddingAnts() + " food items!");
            }
            addAntsButtonText.setBackground(addAntsButtonHover);
        });
        addAntsUIButtonComponent.setOnTouchUp(() -> addAntsButtonText.setBackground(addAntsButtonNormal));

        GameObject addAntsCostIndicatorGO = createGameObject(x + 70, y - 80);
        addAntsCostUIText = addAntsCostIndicatorGO.addComponent(TextRendererComponent.class);
        addAntsCostUIText.setText(String.valueOf(GameManager.getInstance().getFoodCostForAddingAnts()));
        addAntsCostUIText.setFont(gameFont);
        addAntsCostUIText.setSize(35);
        addAntsCostUIText.setBackground(redCircleIcon);
        addAntsCostUIText.setBackgroundSize(40f, 40f);
        addAntsCostUIText.setVerticalAlign(Graphics.VerticalAlign.CENTER);
        addAntsCostUIText.setHorizontalAlign(Graphics.HorizontalAlign.CENTER);
        addAntsCostUIText.setColor(Color.WHITE);
        addAntsCostUIText.setLayer(0);
        addAntsCostUIText.setIsUIElement(true);

        GameObject antBoostButtonGO = createGameObject(x - 200f, y);

        TextRendererComponent antBoostButtonText = antBoostButtonGO.addComponent(TextRendererComponent.class);
        antBoostButtonText.setText("");
        antBoostButtonText.setFont(gameFont);
        antBoostButtonText.setBackground(antBoostButtonNormal);
        antBoostButtonText.setBackgroundSize(buttonWidth, buttonHeight);
        antBoostButtonText.setVerticalAlign(Graphics.VerticalAlign.BOTTOM);
        antBoostButtonText.setHorizontalAlign(Graphics.HorizontalAlign.CENTER);
        antBoostButtonText.setColor(Color.BLACK);
        antBoostButtonText.setLayer(0);
        antBoostButtonText.setIsUIElement(true);

        UIButtonComponent antBoostUIButtonComponent = antBoostButtonGO.addComponent(UIButtonComponent.class);
        antBoostUIButtonComponent.setIsTouchable(true);
        antBoostUIButtonComponent.setBounds(antBoostButtonGO.getX() - buttonWidth / 2f, antBoostButtonGO.getY() - buttonHeight / 2f, buttonWidth, buttonHeight);
        antBoostUIButtonComponent.setOnTouchDown(() -> {
            if (isTutorialActive || isPaused()) return;

            buttonSound.play(buttonSoundVolume);

            if (GameManager.getInstance().getCollectedFoodCount() >= GameManager.getInstance().getFoodCostForAntBoost()) {
                GameManager.getInstance().decreaseCollectedFoodCount(GameManager.getInstance().getFoodCostForAntBoost());
                GameManager.getInstance().boostAntSpeed();
                isAntBoostActive = true;
                antBoostElapsedTime = 0f;
            } else {
                showPopup("Need " + GameManager.getInstance().getFoodCostForAntBoost() + " food items!");
            }

            antBoostButtonText.setBackground(antBoostButtonHover);
        });
        antBoostUIButtonComponent.setOnTouchUp(() -> antBoostButtonText.setBackground(antBoostButtonNormal));

        GameObject antBoostCostIndicatorGO = createGameObject(x - 200f + 70, y - 80);
        antBoostCostUIText = antBoostCostIndicatorGO.addComponent(TextRendererComponent.class);
        antBoostCostUIText.setText(String.valueOf(GameManager.getInstance().getFoodCostForAntBoost()));
        antBoostCostUIText.setFont(gameFont);
        antBoostCostUIText.setSize(35);
        antBoostCostUIText.setBackground(redCircleIcon);
        antBoostCostUIText.setBackgroundSize(40f, 40f);
        antBoostCostUIText.setVerticalAlign(Graphics.VerticalAlign.CENTER);
        antBoostCostUIText.setHorizontalAlign(Graphics.HorizontalAlign.CENTER);
        antBoostCostUIText.setColor(Color.WHITE);
        antBoostCostUIText.setLayer(0);
        antBoostCostUIText.setIsUIElement(true);

        /*
         * PAUSA MENU
         */

        GameObject pauseButtonGO = createGameObject(10f, 10f);

        SpriteRendererComponent pauseSprite = pauseButtonGO.addComponent(SpriteRendererComponent.class);
        pauseSprite.setImage(pauseButtonNormal);
        pauseSprite.setSize(84, 84);
        pauseSprite.setLayer(0);
        pauseSprite.setIsUIElement(true);

        UIButtonComponent pauseButton = pauseButtonGO.addComponent(UIButtonComponent.class);
        pauseButton.setIsTouchable(true);
        pauseButton.setBounds(pauseButtonGO.getX(), pauseButtonGO.getY(), pauseSprite.getWidth(), pauseSprite.getHeight());

        pauseButton.setOnTouchDown(() -> {
            if (isTutorialActive || isPaused()) return;

            showPauseMenu();
            buttonSound.play(buttonSoundVolume);
            pauseSprite.setImage(pauseButtonHover);
        });

        pauseButton.setOnTouchUp(() -> pauseSprite.setImage(pauseButtonNormal));

        /*
         * RAIN PARTICLE SYSTEM
         */

        GameObject rainGO = createGameObject();

        rainParticleSystem = rainGO.addComponent(ParticleSystemComponent.class);
        rainParticleSystem.setParticleRadius(4f);

        ParticleSystemRendererComponent rainRenderer = rainGO.addComponent(ParticleSystemRendererComponent.class);
        rainRenderer.setParticleSystemComponent(rainParticleSystem);
        rainRenderer.setIsUIElement(true);
        rainRenderer.setLayer(-1);
        rainRenderer.setColor(Color.CYAN);
    }

    @Override
    public void update(float deltaTime) {
        super.update(deltaTime);

        if (isTutorialActive || isPaused()) return;

        /*
         * ZOOM BUTTONS INTERACTIVITY
         */

        if (zoom == ZOOM_MAX) {
            zoomInUIButton.setIsTouchable(false);
            zoomInButtonSprite.setAlpha(0.8f);
        } else {
            zoomInUIButton.setIsTouchable(true);
            zoomInButtonSprite.setAlpha(1f);
        }

        if (zoom == ZOOM_MIN) {
            zoomOutUIButton.setIsTouchable(false);
            zoomOutButtonSprite.setAlpha(0.8f);
        } else {
            zoomOutUIButton.setIsTouchable(true);
            zoomOutButtonSprite.setAlpha(1f);
        }

        /*
         * ARROW BUTTONS INTERACTIVITY
         */

        float worldLeft = 0f;
        float worldRight = mapWidth;
        float worldBottom = 0f;
        float worldTop = mapHeight;

        float playerX = controllerGO.getX();
        float playerY = controllerGO.getY();

        float marginX = (screenWidth / 2f) / zoom;
        float marginY = (screenHeight / 2f) / zoom;

        float leftEdge = worldLeft + marginX;
        float rightEdge = worldRight - marginX;
        float topEdge = worldBottom + marginY;
        float bottomEdge = worldTop - marginY;

        boolean canMoveLeft = playerX > leftEdge;
        boolean canMoveRight = playerX < rightEdge;
        boolean canMoveDown = playerY < bottomEdge;
        boolean canMoveUp = playerY > topEdge;

        arrowLeftButton.setIsTouchable(canMoveLeft);
        if (!canMoveLeft)
            arrowLeftSprite.setAlpha(0.8f);
        else
            arrowLeftSprite.setAlpha(1f);

        arrowRightButton.setIsTouchable(canMoveRight);
        if (!canMoveRight)
            arrowRightSprite.setAlpha(0.8f);
        else
            arrowRightSprite.setAlpha(1f);

        arrowUpButton.setIsTouchable(canMoveUp);
        if (!canMoveUp)
            arrowUpSprite.setAlpha(0.8f);
        else
            arrowUpSprite.setAlpha(1f);

        arrowDownButton.setIsTouchable(canMoveDown);
        if (!canMoveDown)
            arrowDownSprite.setAlpha(0.8f);
        else
            arrowDownSprite.setAlpha(1f);

        /*
         * SPAWN FOOD EVERY FOOD_SPAWN_INTERVAL SECONDS
         */

        spawnFoodTimer += deltaTime;
        if (spawnFoodTimer >= GameManager.getInstance().getFoodSpawnInterval()) {
            spawnRandomFood(GameManager.getInstance().getFoodSpawnAmount(), minX, maxX, minY, maxY);
            spawnFoodTimer = 0f;
        }

        /*
         * SPAWN TOXIC BARREL
         */

        spawnBarrelTimer += deltaTime;
        if (spawnBarrelTimer >= GameManager.getInstance().getBarrelSpawnInterval()) {
            spawnRandomBarrels(GameManager.getInstance().getBarrelSpawnAmount(), minX + 100, maxX - 100, minY + 100, maxY - 100);
            spawnBarrelTimer = 0f;
        }

        /*
         * ANT FSM STEP
         */

        for (int i = 0; i < ants.size(); i++) {
            GameObject antGO = ants.get(i);
            AntMemoryComponent antMemory = antMemoryComponents.get(i);
            FiniteStateMachine antFSM = antFSMs.get(i);

            antActions.clear();
            antActions.addAll(antFSM.stepAndGetActions(antMemory.getTarget()));
            for (Action action : antActions)
                action.execute(antGO, deltaTime);
        }

        /*
         * LEVEL ANT NEST
         */

        if (ants.size() >= nextLevelThreshold) {
            GameManager.getInstance().levelUpAntNest();

            antNestLevelUIText.setText("Level: " + GameManager.getInstance().getAntNestLevel());
            addAntsCostUIText.setText(String.valueOf(GameManager.getInstance().getFoodCostForAddingAnts()));
            antBoostCostUIText.setText(String.valueOf(GameManager.getInstance().getFoodCostForAntBoost()));

            nextLevelThreshold += 5 + GameManager.getInstance().getAntNestLevel() / 2;
        }

        /*
         * UI UPDATE
         */

        // Timer update
        GameManager.getInstance().updateTimer(deltaTime);
        timerUIText.setText(GameManager.getInstance().getFormattedTimer());

        // Food collected
        foodCountUIText.setText(String.valueOf(GameManager.getInstance().getCollectedFoodCount()));

        // Ant in the world
        antCountUIText.setText(String.valueOf(getNumberOfAnts()));

        /*
         * ACTION ANT BOOST
         */

        // Reset ants boost after ANT_BOOST_DURATION seconds
        if (isAntBoostActive) {
            antBoostElapsedTime += deltaTime;
            if (antBoostElapsedTime >= GameManager.getInstance().getAntBoostDuration()) {
                GameManager.getInstance().resetAntSpeed();
                isAntBoostActive = false;
                antBoostElapsedTime = 0f;
            }
        }

        /*
         * WIN / TIME-OVER CHECK
         */

        if ((GameManager.getInstance().isLevelTimeFinished() || getNumberOfAnts() == 0 || GameManager.getInstance().isVictoryReached()) && !isPaused() && !isTutorialActive) {
            if (isPopupActive)
                closePopupInstant();

            boolean isNewRecord = GameManager.getInstance().getAntNestLevel() > saveGame.getInt("antNestLevel", 0);
            if (isNewRecord)
                saveGame.setInt("antNestLevel", GameManager.getInstance().getAntNestLevel());

            // Display the time finished UI
            timeUpUI(isNewRecord);

            // Remove all ants from scene
            for (GameObject antGO : ants) {
                removeGameObject(antGO);
            }
        }

        /*
         * POPUP
         */

        if (isPopupActive) {
            popupElapsedTimer += deltaTime;

            if (!isPopupFadingOut) {
                // Fade in
                if (popupAlpha < 1f) {
                    popupAlpha += deltaTime / POPUP_FADE_DURATION;
                    if (popupAlpha > 1f)
                        popupAlpha = 1f;
                }

                if (popupElapsedTimer >= POPUP_DISPLAY_DURATION) {
                    startFadeOut();
                }
            } else {
                // Fade out
                popupAlpha -= deltaTime / POPUP_FADE_DURATION;
                if (popupAlpha <= 0f) {
                    popupAlpha = 0f;
                    closePopupInstant();
                }
            }

            popupUIText.setAlpha(popupAlpha);
        }

        /*
         * RAIN SPAWN
         */

        rainStartTimer += deltaTime;
        if (!GameManager.getInstance().isRaining() && rainStartTimer >= GameManager.getInstance().getRainStartDelay()) {
            GameManager.getInstance().setRaining(true);
            GameManager.getInstance().reduceAntSpeed();
            rainStartTimer = 0f;
        }

        if (GameManager.getInstance().isRaining()) {
            rainParticleSpawnTimer += deltaTime;

            if (rainParticleSpawnTimer > 0.03f) {
                rainParticleSpawnTimer = 0f;

                float x = random.nextFloat() * screenWidth;
                float y = 0f;

                rainParticleSystem.createParticleGroup(
                        x,
                        y,
                        0.1f,
                        0.3f,
                        ParticleSystemComponent.GROUP_SOLID,
                        ParticleSystemComponent.PARTICLE_WATER,
                        8f
                );
            }

            rainDurationTimer += deltaTime;
            if (rainDurationTimer >= GameManager.getInstance().getRainDuration()) {
                GameManager.getInstance().setRaining(false);
                GameManager.getInstance().resetAntSpeed();
                rainDurationTimer = 0f;
            }
        }
    }

    @Override
    public void resume() {
        super.resume();

        if (menuPauseIsShown) {
            setPaused(true);
        }
    }

    /**
     * Loads level configuration from a JSON file and updates GameManager values.
     *
     * @param context  Android context.
     * @param filename path to the JSON configuration file.
     */
    public void loadGameData(Context context, String filename) {
        GameConfig config = GameConfigLoader.loadConfig(context, filename);

        if (config != null) {
            GameManager.getInstance().setAntNestLevelToWin(config.getAntNestLevelToWin());
            GameManager.getInstance().setLevelTime(config.getLevelTime());
            GameManager.getInstance().setStartingAnts(config.getStartingAnts());
            GameManager.getInstance().setStartingFood(config.getStartingFood());
            GameManager.getInstance().setAntNestLevel(config.getStartingAntNestLevel());
            GameManager.getInstance().setBaseAntSpeed(config.getAntSpeed());
            GameManager.getInstance().setAntBoostSpeed(config.getAntBoostSpeed());
            GameManager.getInstance().setAntBoostDuration(config.getAntBoostDuration());
            GameManager.getInstance().setFoodSpawnAmount(config.getFoodSpawnAmount());
            GameManager.getInstance().setFoodSpawnInterval(config.getFoodSpawnInterval());
            GameManager.getInstance().setBarrelSpawnAmount(config.getBarrelSpawnAmount());
            GameManager.getInstance().setBarrelSpawnInterval(config.getBarrelSpawnInterval());
            GameManager.getInstance().setFoodCostForAddingAnts(config.getFoodCostForAddingAnts());
            GameManager.getInstance().setFoodCostForAntBoost(config.getFoodCostForAntBoost());
            GameManager.getInstance().setAntCostIncrement(config.getAntCostIncrement());
            GameManager.getInstance().setBoostCostIncrement(config.getBoostCostIncrement());
            GameManager.getInstance().setTimeBonusPerFood(config.getTimeBonusPerFood());
            GameManager.getInstance().setTimePenaltyPerAntDestroyed(config.getTimePenaltyPerAntDestroyed());
            GameManager.getInstance().setRainStartDelay(config.getRainStartDelay());
            GameManager.getInstance().setRainDuration(config.getRainDuration());
        }
    }

    /**
     * Loads game sounds.
     */
    public void loadSounds() {
        buttonSound = getSound(Assets.AUDIO_BUTTON);
        antDeathSound = getSound(Assets.AUDIO_ANT_DEATH);
        gameOverSound = getSound(Assets.AUDIO_GAME_OVER);
    }

    /**
     * Loads game images.
     */
    public void loadImages() {
        // Image tutorial
        tutorialStep0 = getImage(Assets.TUTORIAL_STEP_0);
        tutorialStep1 = getImage(Assets.TUTORIAL_STEP_1);
        tutorialStep2 = getImage(Assets.TUTORIAL_STEP_2);
        tutorialStep3 = getImage(Assets.TUTORIAL_STEP_3);
        tutorialStep4 = getImage(Assets.TUTORIAL_STEP_4);
        tutorialStep5 = getImage(Assets.TUTORIAL_STEP_5);
        tutorialStep6 = getImage(Assets.TUTORIAL_STEP_6);

        // Image level
        backgroundLevel = getImage(Assets.BACKGROUND_LEVEL_1);
        panelTextBackground = getImage(Assets.PANEL_TEXT);
        panelTimerBackground = getImage(Assets.PANEL_TIME);
        panelFoodCountBackground = getImage(Assets.PANEL_FOOD_COUNT);
        panelAntCountBackground = getImage(Assets.PANEL_ANT_COUNT);
        arrowLeftNormal = getImage(Assets.CONTROL_LEFT);
        arrowLeftHover = getImage(Assets.CONTROL_LEFT_HOVER);
        arrowRightNormal = getImage(Assets.CONTROL_RIGHT);
        arrowRightHover = getImage(Assets.CONTROL_RIGHT_HOVER);
        arrowDownNormal = getImage(Assets.CONTROL_DOWN);
        arrowDownHover = getImage(Assets.CONTROL_DOWN_HOVER);
        arrowUpNormal = getImage(Assets.CONTROL_UP);
        arrowUpHover = getImage(Assets.CONTROL_UP_HOVER);
        zoomInButton = getImage(Assets.BUTTON_ZOOM_IN);
        zoomOutButton = getImage(Assets.BUTTON_ZOOM_OUT);
        antNestSprite = getImage(Assets.ANT_NEST_SPRITE);
        fruitSprite = getImage(Assets.SPRITE_FRUIT);
        addAntsButtonNormal = getImage(Assets.BUTTON_ADD_ANTS);
        addAntsButtonHover = getImage(Assets.BUTTON_ADD_ANTS_HOVER);
        redCircleIcon = getImage(Assets.RED_CIRCLE);
        antBoostButtonNormal = getImage(Assets.BUTTON_ANT_BOOST);
        antBoostButtonHover = getImage(Assets.BUTTON_ANT_BOOST_HOVER);
        pauseButtonNormal = getImage(Assets.BUTTON_PAUSE);
        pauseButtonHover = getImage(Assets.BUTTON_PAUSE_HOVER);
        antSprite = getImage(Assets.SPRITE_ANT);
        toxicBarrelSprite = getImage(Assets.TOXIC_BARREL);
        backgroundShadowOverlay80 = getImage(Assets.BACKGROUND_SHADOW_80);
        repeatButton = getImage(Assets.BUTTON_REPEAT);
        homeButton = getImage(Assets.BUTTON_HOME);
        soundOnButton = getImage(Assets.BUTTON_SOUND_ON);
        soundOffButton = getImage(Assets.BUTTON_SOUND_OFF);
        emptyButton = getImage(Assets.BUTTON_EMPTY_DEFAULT);
    }

    /**
     * Starts the tutorial, showing tutorial images and texts step by step.
     */
    private void tutorial() {
        isTutorialActive = true;

        tutorialImages.clear();
        tutorialTexts.clear();

        // Load images
        tutorialImages.add(tutorialStep0);
        tutorialImages.add(tutorialStep1);
        tutorialImages.add(tutorialStep2);
        tutorialImages.add(tutorialStep3);
        tutorialImages.add(tutorialStep4);
        tutorialImages.add(tutorialStep5);
        tutorialImages.add(tutorialStep6);
        tutorialImages.add(tutorialStep0);
        tutorialImages.add(tutorialStep0);
        tutorialImages.add(tutorialStep0);

        // Tutorial texts
        tutorialTexts.add("Welcome! Tap to continue");
        tutorialTexts.add("Use arrows to move in level");
        tutorialTexts.add("Boost or spawn ants");
        tutorialTexts.add("Check your counters");
        tutorialTexts.add("Grow your own ant colony");
        tutorialTexts.add("Watch the timer");
        tutorialTexts.add("Zoom in/out the level");
        tutorialTexts.add("Watch out! Toxic barrels!");
        tutorialTexts.add("Watch out! Rain slows ants!");
        tutorialTexts.add("Reach level 20!");

        // Text
        tutorialText = createGameObject(screenWidth / 2f, screenHeight / 2f + 300f).addComponent(TextRendererComponent.class);
        tutorialText.setFont(gameFont);
        tutorialText.setSize(40);
        tutorialText.setBackground(panelTextBackground);
        tutorialText.setBackgroundSize(600f, 200f);
        tutorialText.setHorizontalAlign(Graphics.HorizontalAlign.CENTER);
        tutorialText.setVerticalAlign(Graphics.VerticalAlign.CENTER);
        tutorialText.setLayer(201);
        tutorialText.setIsUIElement(true);

        // Tutorial image
        imageGO = createGameObject(screenWidth / 2f, screenHeight / 2f);
        tutorialImage = imageGO.addComponent(SpriteRendererComponent.class);
        tutorialImage.setPivot(0.5f, 0.5f);
        tutorialImage.setLayer(200);
        tutorialImage.setIsUIElement(true);

        // Full screen button
        fullScreenButtonGO = createGameObject(screenWidth / 2f, screenHeight / 2f);
        UIButtonComponent fullScreenButton = fullScreenButtonGO.addComponent(UIButtonComponent.class);
        fullScreenButton.setIsTouchable(true);
        fullScreenButton.setBounds(0, 0, screenWidth, screenHeight);
        fullScreenButton.setOnTouchDown(() -> {
            stepIndex++;
            showTutorialStep();
        });

        showTutorialStep();
    }

    /**
     * Displays the current tutorial step.
     */
    private void showTutorialStep() {
        if (stepIndex >= tutorialTexts.size()) {
            saveGame.setBoolean("isTutorialActive", false);
            isTutorialActive = false;

            saveGame.setBoolean("hasSeenTutorial", true);
            hasSeenTutorial = true;

            removeGameObject(tutorialText.getOwner());
            removeGameObject(tutorialImage.getOwner());
            removeGameObject(imageGO);
            removeGameObject(fullScreenButtonGO);
            tutorialImages.clear();
            tutorialTexts.clear();
            return;
        }

        // Update text
        tutorialText.setText(tutorialTexts.get(stepIndex));

        // Update image
        tutorialImage.setImage(tutorialImages.get(stepIndex));
        tutorialImage.setSize(game.getGraphics().getWidth(), game.getGraphics().getHeight());
    }

    /**
     * Creates a specified number of ants at the ant nest.
     *
     * @param antNest      the GameObject representing the ant nest.
     * @param numberOfAnts the number of ants to create.
     */
    public void createAnts(GameObject antNest, int numberOfAnts) {
        for (int i = 0; i < numberOfAnts; i++) {

            /*
             * ANT GAME OBJECT
             */

            GameObject antGO = createGameObject(antNest.getX(), antNest.getY());

            // Add a sprite renderer to display the ant
            SpriteRendererComponent antSpriteRendererComponent = antGO.addComponent(SpriteRendererComponent.class);
            antSpriteRendererComponent.setImage(this.antSprite);
            antSpriteRendererComponent.setSrcSize(this.antSprite.getWidth() / Assets.SPRITE_ANT_COLS, this.antSprite.getHeight() / Assets.SPRITE_ANT_ROWS);
            antSpriteRendererComponent.setSize(20f, 30f);
            antSpriteRendererComponent.setPivot(0.5f, 0.5f);
            antSpriteRendererComponent.setLayer(1);

            // Add a dynamic rigid body for physics simulation
            RigidBody antRigidBody = antGO.addComponent(RigidBody.class);
            antRigidBody.setType(BodyType.DYNAMIC);

            // Add a box collider to detect interactions
            BoxCollider antBoxCollider = antRigidBody.addCollider(BoxCollider.create(10f, 30f));
            antBoxCollider.setIsSensor(true);

            // Add animation for ant movement
            AnimationControllerComponent antAnimationController = antGO.addComponent(AnimationControllerComponent.class);

            SpriteAnimation antWalk = new SpriteAnimation(antSpriteRendererComponent, 0, 0, this.antSprite.getWidth() / Assets.SPRITE_ANT_COLS, this.antSprite.getHeight() / Assets.SPRITE_ANT_ROWS, 62, 0.0000000000001f);
            antWalk.setLooping(true);

            antAnimationController.addAnimation("antWalk", antWalk);

            antAnimationController.selectAnimation("antWalk");
            antAnimationController.play();

            /*
             * ANT MEMORY
             */

            AntMemoryComponent antMemory = antGO.addComponent(AntMemoryComponent.class);
            antMemoryComponents.add(antMemory);

            /*
             * ANT FSM
             */

            FiniteStateMachine antFSM = new FiniteStateMachine(antGO, new WanderState());
            antFSMs.add(antFSM);

            ants.add(antGO);
        }
    }

    /**
     * Returns the total number of ants currently in the scene.
     */
    public int getNumberOfAnts() {
        return ants.size();
    }

    /**
     * Removes a specific ant from the level and cleans up its components.
     *
     * @param ant the ant GameObject to remove.
     */
    public void removeAnt(GameObject ant) {
        int index = ants.indexOf(ant);
        if (index != -1) {
            ants.remove(index);
            antMemoryComponents.remove(index);
            antFSMs.remove(index);
        }
    }

    /**
     * Plays the ant death sound.
     */
    public void playAntDeathSound() {
        antDeathSound.play(0.4f);
    }

    /**
     * Creates a food GameObject with physics and sprite configuration.
     *
     * @param x                 x-position.
     * @param y                 y-position.
     * @param foodImage         sprite sheet.
     * @param spriteCols        number of columns in the sprite sheet.
     * @param spriteRows        number of rows in the sprite sheet.
     * @param positionInSpriteX source X coordinate in sprite sheet.
     * @param positionInSpriteY source Y coordinate in sprite sheet.
     * @param widthCollider     collider width.
     * @param heightCollider    collider height.
     * @param density           physics density.
     * @return the created food GameObject.
     */
    public GameObject createFood(float x, float y, Pixmap foodImage, int spriteCols, int spriteRows, int positionInSpriteX, int positionInSpriteY, float widthCollider, float heightCollider, float density) {
        GameObject foodGO = createGameObject(x, y);

        // Add sprite renderer for the food
        SpriteRendererComponent foodSprite = foodGO.addComponent(SpriteRendererComponent.class);
        foodSprite.setImage(foodImage);
        foodSprite.setSrcSize(foodImage.getWidth() / spriteCols, foodImage.getHeight() / spriteRows);
        foodSprite.setSrcPosition(positionInSpriteX, positionInSpriteY);
        foodSprite.setSize(20f, 20f);
        foodSprite.setPivot(0.5f, 0.5f);
        foodSprite.setLayer(2);

        // Add rigidBody
        RigidBody foodRigidBody = foodGO.addComponent(RigidBody.class);
        foodRigidBody.setType(BodyType.DYNAMIC);

        // Add box collider
        BoxCollider foodBoxCollider = foodRigidBody.addCollider(BoxCollider.create(widthCollider, heightCollider));
        foodBoxCollider.setDensity(density);
        foodBoxCollider.setIsSensor(true);

        return foodGO;
    }

    /**
     * Spawns multiple food GameObjects at random positions within the spawn area.
     *
     * @param amount number of food items to spawn.
     * @param minX   minimum X coordinate.
     * @param maxX   maximum X coordinate.
     * @param minY   minimum Y coordinate.
     * @param maxY   maximum Y coordinate.
     */
    public void spawnRandomFood(int amount, float minX, float maxX, float minY, float maxY) {
        if (foodTypes.isEmpty()) return;

        for (int i = 0; i < amount; i++) {
            // Random position
            float x = minX + random.nextFloat() * (maxX - minX);
            float y = minY + random.nextFloat() * (maxY - minY);

            // Random fruit type
            FoodType type = foodTypes.get(random.nextInt(foodTypes.size()));
            float randomWeight = 1f + (float) Math.random() * (1f - 1.5f);

            GameManager.getInstance().registerFood((createFood(
                    x,
                    y,
                    fruitSprite,
                    Assets.SPRITE_FRUIT_COLS,
                    Assets.SPRITE_FRUIT_ROWS,
                    type.srcX,
                    type.srcY,
                    20f,
                    20f,
                    randomWeight
            )));
        }
    }

    /**
     * Spawns multiple toxic barrels at random positions within the spawn area.
     *
     * @param count number of barrels to spawn.
     * @param minX  minimum X coordinate.
     * @param maxX  maximum X coordinate.
     * @param minY  minimum Y coordinate.
     * @param maxY  maximum Y coordinate.
     */
    public void spawnRandomBarrels(int count, float minX, float maxX, float minY, float maxY) {
        for (int i = 0; i < count; i++) {
            float x = minX + random.nextFloat() * (maxX - minX);
            float y = minY + random.nextFloat() * (maxY - minY);

            GameObject barrelGO = createGameObject(x, y);

            SpriteRendererComponent barrelRenderer = barrelGO.addComponent(SpriteRendererComponent.class);
            barrelRenderer.setImage(toxicBarrelSprite);
            barrelRenderer.setSize(50f, 75f);
            barrelRenderer.setPivot(0.5f, 0.5f);
            barrelRenderer.setLayer(1);

            barrelGO.addComponent(AntDestroyOnCollisionComponent.class);

            RigidBody barrelRigidBody = barrelGO.addComponent(RigidBody.class);
            barrelRigidBody.setType(BodyType.STATIC);
            barrelRigidBody.addCollider(BoxCollider.create(barrelRenderer.getWidth() / 1.5f, barrelRenderer.getHeight() / 1.5f));

            WorldTouchComponent barrelTouch = barrelGO.addComponent(WorldTouchComponent.class);
            barrelTouch.setBounds(barrelRenderer.getWidth(), barrelRenderer.getHeight());
            barrelTouch.setCamera(cameraComponent, game.getGraphics().getWidth(), game.getGraphics().getHeight());

            barrelTouch.setOnTouchDown(() -> {
                buttonSound.play(buttonSoundVolume);
                if (GameManager.getInstance().getCollectedFoodCount() >= 1) {
                    GameManager.getInstance().decreaseCollectedFoodCount(1);
                    barrelGO.destroy();
                } else {
                    showPopup("Need 1 food items!");
                }
            });
        }
    }

    /**
     * Displays the pause menu with options to resume, repeat, go home, or toggle music.
     */
    private void showPauseMenu() {
        menuPauseIsShown = true;
        setPaused(true);

        // Background shadow overlay
        GameObject shadowGO = createGameObject();
        SpriteRendererComponent shadow = shadowGO.addComponent(SpriteRendererComponent.class);
        shadow.setImage(backgroundShadowOverlay80);
        shadow.setSize(game.getGraphics().getWidth(), game.getGraphics().getHeight());
        shadow.setLayer(99);
        shadow.setIsUIElement(true);

        // Title
        GameObject pauseGO = createGameObject(game.getGraphics().getWidth() / 2f, game.getGraphics().getHeight() / 2f - 150);

        TextRendererComponent pauseText = pauseGO.addComponent(TextRendererComponent.class);
        pauseText.setText("PAUSE");
        pauseText.setFont(gameFont);
        pauseText.setSize(50);
        pauseText.setBackground(panelTextBackground);
        pauseText.setBackgroundSize(642f, 232f);
        pauseText.setHorizontalAlign(Graphics.HorizontalAlign.CENTER);
        pauseText.setLayer(100);
        pauseText.setIsUIElement(true);

        // Repeat level button
        GameObject repeatButtonGO = createGameObject(game.getGraphics().getWidth() / 2f - 50f, game.getGraphics().getHeight() / 2f + 20f);
        SpriteRendererComponent repeatButtonSprite = repeatButtonGO.addComponent(SpriteRendererComponent.class);
        repeatButtonSprite.setImage(repeatButton);
        repeatButtonSprite.setSize(84f, 84f);
        repeatButtonSprite.setPivot(0.5f, 0.5f);
        repeatButtonSprite.setLayer(100);
        repeatButtonSprite.setIsUIElement(true);
        UIButtonComponent repeatUIButtonComponent = repeatButtonGO.addComponent(UIButtonComponent.class);
        repeatUIButtonComponent.setIsTouchable(true);
        repeatUIButtonComponent.setBounds(repeatButtonGO.getX() - repeatButtonSprite.getWidth() / 2f, repeatButtonGO.getY() - repeatButtonSprite.getHeight() / 2f, repeatButtonSprite.getWidth(), repeatButtonSprite.getHeight());
        repeatUIButtonComponent.setOnTouchDown(() -> {
            buttonSound.play(buttonSoundVolume);
            loadScene(getClass());
        });

        // Music button
        GameObject musicButtonGO = createGameObject(game.getGraphics().getWidth() / 2f + 50, game.getGraphics().getHeight() / 2f + 20);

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

        // Resume button
        GameObject resumeButtonGO = createGameObject(game.getGraphics().getWidth() / 2f, game.getGraphics().getHeight() / 2f + 150);

        // Game ends button
        GameObject gameEndsButtonGO = createGameObject(game.getGraphics().getWidth() / 2f, game.getGraphics().getHeight() / 2f + 250);

        TextRendererComponent resumeText = resumeButtonGO.addComponent(TextRendererComponent.class);
        resumeText.setText("RESUME");
        resumeText.setSize(50);
        resumeText.setFont(gameFont);
        resumeText.setBackground(emptyButton);
        resumeText.setBackgroundSize(196f, 84f);
        resumeText.setVerticalAlign(Graphics.VerticalAlign.CENTER);
        resumeText.setHorizontalAlign(Graphics.HorizontalAlign.CENTER);
        resumeText.setColor(Color.BLACK);
        resumeText.setLayer(100);
        resumeText.setIsUIElement(true);

        UIButtonComponent resumeUIButtonComponent = resumeButtonGO.addComponent(UIButtonComponent.class);
        resumeUIButtonComponent.setIsTouchable(true);
        resumeUIButtonComponent.setBounds(resumeButtonGO.getX() - resumeText.getBackground().getWidth() / 2f, resumeButtonGO.getY() - resumeText.getBackground().getHeight() / 2f, resumeText.getBackground().getWidth(), resumeText.getBackground().getHeight());
        resumeUIButtonComponent.setOnTouchDown(() -> {
            menuPauseIsShown = false;
            setPaused(false);

            buttonSound.play(buttonSoundVolume);

            removeGameObject(shadowGO);
            removeGameObject(musicButtonGO);
            removeGameObject(repeatButtonGO);
            removeGameObject(pauseGO);
            removeGameObject(resumeButtonGO);
            removeGameObject(gameEndsButtonGO);
        });

        TextRendererComponent gameEndsText = gameEndsButtonGO.addComponent(TextRendererComponent.class);
        gameEndsText.setText("ENDS");
        gameEndsText.setSize(50);
        gameEndsText.setFont(gameFont);
        gameEndsText.setBackground(emptyButton);
        gameEndsText.setBackgroundSize(196f, 84f);
        gameEndsText.setVerticalAlign(Graphics.VerticalAlign.CENTER);
        gameEndsText.setHorizontalAlign(Graphics.HorizontalAlign.CENTER);
        gameEndsText.setColor(Color.BLACK);
        gameEndsText.setLayer(100);
        gameEndsText.setIsUIElement(true);

        UIButtonComponent gameEndsUIButtonComponent = gameEndsButtonGO.addComponent(UIButtonComponent.class);
        gameEndsUIButtonComponent.setIsTouchable(true);
        gameEndsUIButtonComponent.setBounds(gameEndsButtonGO.getX() - gameEndsText.getBackground().getWidth() / 2f, gameEndsButtonGO.getY() - gameEndsText.getBackground().getHeight() / 2f, gameEndsText.getBackground().getWidth(), gameEndsText.getBackground().getHeight());
        gameEndsUIButtonComponent.setOnTouchDown(() -> {
            buttonSound.play(buttonSoundVolume);

            removeGameObject(shadowGO);
            removeGameObject(musicButtonGO);
            removeGameObject(repeatButtonGO);
            removeGameObject(pauseGO);
            removeGameObject(resumeButtonGO);
            removeGameObject(gameEndsButtonGO);

            boolean isNewRecord = GameManager.getInstance().getAntNestLevel() > saveGame.getInt("antNestLevel", 0);
            if (isNewRecord)
                saveGame.setInt("antNestLevel", GameManager.getInstance().getAntNestLevel());

            // Display the time finished UI
            timeUpUI(isNewRecord);
        });
    }

    /**
     * Displays the "time up" overlay when the level ends, with options to repeat, or go home.
     *
     * @param isNewRecord whether the current level is a new record.
     */
    public void timeUpUI(boolean isNewRecord) {
        setPaused(true);
        gameOverSound.play(1.0f);

        // Background shadow overlay
        SpriteRendererComponent sprite = createGameObject().addComponent(SpriteRendererComponent.class);
        sprite.setImage(backgroundShadowOverlay80);
        sprite.setSize(game.getGraphics().getWidth(), game.getGraphics().getHeight());
        sprite.setIsUIElement(true);
        sprite.setLayer(99);

        // Record text
        TextRendererComponent recordText = createGameObject(game.getGraphics().getWidth() / 2f, game.getGraphics().getHeight() / 2f - 350f).addComponent(TextRendererComponent.class);
        recordText.setSize(50);
        recordText.setFont(gameFont);
        recordText.setColor(Color.YELLOW);
        recordText.setHorizontalAlign(Graphics.HorizontalAlign.CENTER);
        recordText.setLayer(100);
        recordText.setIsUIElement(true);

        // Win text
        TextRendererComponent winText = createGameObject(game.getGraphics().getWidth() / 2f, game.getGraphics().getHeight() / 2f - 150f).addComponent(TextRendererComponent.class);
        winText.setSize(50);
        winText.setFont(gameFont);
        winText.setBackground(panelTextBackground);
        winText.setBackgroundSize(642f, 232f);
        winText.setHorizontalAlign(Graphics.HorizontalAlign.CENTER);
        winText.setLayer(100);
        winText.setIsUIElement(true);

        if (GameManager.getInstance().isVictoryReached()) {
            // "LEVEL COMPLETE" text
            winText.setText("LEVEL COMPLETE!");
        } else if (isNewRecord) {
            // "NEW RECORD" text
            recordText.setText("NEW RECORD!");
            winText.setText("Game Over!");
        } else {
            winText.setText("Game Over!");
        }

        // Ant nest level text
        TextRendererComponent foodCollectedTextRender = createGameObject(game.getGraphics().getWidth() / 2f, game.getGraphics().getHeight() / 2f + 25f).addComponent(TextRendererComponent.class);
        foodCollectedTextRender.setText("Your ant nest has reached level:");
        foodCollectedTextRender.setSize(45);
        foodCollectedTextRender.setFont(gameFont);
        foodCollectedTextRender.setHorizontalAlign(Graphics.HorizontalAlign.CENTER);
        foodCollectedTextRender.setLayer(100);
        foodCollectedTextRender.setIsUIElement(true);

        TextRendererComponent levelAntNestTextRender = createGameObject(game.getGraphics().getWidth() / 2f, game.getGraphics().getHeight() / 2f + 100f).addComponent(TextRendererComponent.class);
        levelAntNestTextRender.setText(String.valueOf(GameManager.getInstance().getAntNestLevel()));
        levelAntNestTextRender.setSize(60);
        levelAntNestTextRender.setColor(Color.GREEN);
        levelAntNestTextRender.setFont(gameFont);
        levelAntNestTextRender.setHorizontalAlign(Graphics.HorizontalAlign.CENTER);
        levelAntNestTextRender.setLayer(100);
        levelAntNestTextRender.setIsUIElement(true);

        // Repeat level button
        GameObject repeatButtonGO = createGameObject(game.getGraphics().getWidth() / 2f - 50f, game.getGraphics().getHeight() / 2f + 200f);
        SpriteRendererComponent repeatButtonSprite = repeatButtonGO.addComponent(SpriteRendererComponent.class);
        repeatButtonSprite.setImage(repeatButton);
        repeatButtonSprite.setSize(84f, 84f);
        repeatButtonSprite.setPivot(0.5f, 0.5f);
        repeatButtonSprite.setLayer(100);
        repeatButtonSprite.setIsUIElement(true);
        UIButtonComponent repeatUIButtonComponent = repeatButtonGO.addComponent(UIButtonComponent.class);
        repeatUIButtonComponent.setIsTouchable(true);
        repeatUIButtonComponent.setBounds(repeatButtonGO.getX() - repeatButtonSprite.getWidth() / 2f, repeatButtonGO.getY() - repeatButtonSprite.getHeight() / 2f, repeatButtonSprite.getWidth(), repeatButtonSprite.getHeight());
        repeatUIButtonComponent.setOnTouchDown(() -> {
            buttonSound.play(buttonSoundVolume);
            loadScene(getClass());
        });

        // Home button
        GameObject homeButtonGO = createGameObject(game.getGraphics().getWidth() / 2f + 50f, game.getGraphics().getHeight() / 2f + 200f);
        SpriteRendererComponent homeButtonSprite = homeButtonGO.addComponent(SpriteRendererComponent.class);
        homeButtonSprite.setImage(homeButton);
        homeButtonSprite.setSize(84f, 84f);
        homeButtonSprite.setPivot(0.5f, 0.5f);
        homeButtonSprite.setLayer(100);
        homeButtonSprite.setIsUIElement(true);
        UIButtonComponent homeUIButtonComponent = homeButtonGO.addComponent(UIButtonComponent.class);
        homeUIButtonComponent.setIsTouchable(true);
        homeUIButtonComponent.setBounds(homeButtonGO.getX() - homeButtonSprite.getWidth() / 2f, homeButtonGO.getY() - homeButtonSprite.getHeight() / 2f, homeButtonSprite.getWidth(), homeButtonSprite.getHeight());
        homeUIButtonComponent.setOnTouchDown(() -> {
            buttonSound.play(buttonSoundVolume);
            loadScene(MainMenu.class);
        });
    }

    /**
     * Shows a popup message on the screen.
     * Does nothing if a popup is already active.
     *
     * @param message the text to display in the popup.
     */
    public void showPopup(String message) {
        if (isPopupActive) return;

        isPopupActive = true;
        isPopupFadingOut = false;
        popupAlpha = 0f;
        popupElapsedTimer = 0f;

        float centerX = game.getGraphics().getWidth() / 2f;
        float centerY = game.getGraphics().getHeight() / 2f;

        // PANEL
        popupGO = createGameObject(centerX, centerY + 250f);
        popupUIText = popupGO.addComponent(TextRendererComponent.class);
        popupUIText.setText(message);
        popupUIText.setFont(gameFont);
        popupUIText.setSize(40);
        popupUIText.setBackground(panelTextBackground);
        popupUIText.setBackgroundSize(500f, 175f);
        popupUIText.setHorizontalAlign(Graphics.HorizontalAlign.CENTER);
        popupUIText.setVerticalAlign(Graphics.VerticalAlign.CENTER);
        popupUIText.setLayer(98);
        popupUIText.setIsUIElement(true);
    }

    /**
     * Starts fading out the currently active popup.
     * Does nothing if no popup is active.
     */
    private void startFadeOut() {
        if (!isPopupActive) return;

        isPopupFadingOut = true;
        popupElapsedTimer = 0f;
    }

    /**
     * Immediately closes the active popup and cleans up its GameObject.
     */
    private void closePopupInstant() {
        if (popupGO != null) {
            removeGameObject(popupGO);
        }

        popupGO = null;
        isPopupActive = false;
        isPopupFadingOut = false;
    }
}