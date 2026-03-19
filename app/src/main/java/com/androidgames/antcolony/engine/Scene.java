package com.androidgames.antcolony.engine;

import android.graphics.Color;
import android.util.ArraySet;

import com.androidgames.antcolony.engine.components.CameraComponent;
import com.androidgames.antcolony.engine.components.Component;
import com.androidgames.antcolony.engine.components.TransformComponent;
import com.androidgames.antcolony.engine.components.animations.AnimationComponent;
import com.androidgames.antcolony.engine.components.behaviours.BehaviourComponent;
import com.androidgames.antcolony.engine.components.inputs.InputComponent;
import com.androidgames.antcolony.engine.components.physics.PhysicsComponent;
import com.androidgames.antcolony.engine.components.physics.RigidBody;
import com.androidgames.antcolony.engine.components.physics.colliders.BoxCollider;
import com.androidgames.antcolony.engine.components.physics.collisions.ContactManager;
import com.androidgames.antcolony.engine.components.rendering.RendererComponent;
import com.androidgames.antcolony.engine.entities.GameObject;
import com.androidgames.antcolony.engine.enums.BodyType;
import com.androidgames.antcolony.engine.enums.ComponentType;
import com.androidgames.antcolony.engine.utils.FPSCounter;
import com.badlogic.androidgames.framework.Game;
import com.badlogic.androidgames.framework.Graphics;
import com.badlogic.androidgames.framework.Input;
import com.badlogic.androidgames.framework.Music;
import com.badlogic.androidgames.framework.Pixmap;
import com.badlogic.androidgames.framework.Pool;
import com.badlogic.androidgames.framework.Screen;
import com.badlogic.androidgames.framework.Sound;
import com.google.fpl.liquidfun.World;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

/**
 * Represents a game scene the manages GameObject, components, physics and rendering.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public class Scene extends Screen {

    /**
     * Scene and physics configuration constants.
     * Includes debug mode, physics iterations, and default gravity.
     */
    public static final boolean DEBUG_MODE = false;
    public static final int VELOCITY_ITERATIONS = 8;
    public static final int POSITION_ITERATIONS = 3;
    public static final int PARTICLE_ITERATIONS = 3;
    private static final float DEFAULT_GRAVITY_X = 0f;
    private static final float DEFAULT_GRAVITY_Y = 9.82f;

    /**
     * Pool of reusable GameObject instances.
     * Used to minimize allocations and improve performance
     */
    private static final Pool<GameObject> gameObjectPools = new Pool<>(GameObject::new, 64);

    /**
     * List of GameObjects waiting to be added or removed from the scene.
     * Processed during the next update cycle.
     */
    private final ArrayList<PendingGameObject> pendingGameObjects = new ArrayList<>();

    /**
     * Collection of GameObject instances currently added to the scene.
     */
    private final ArraySet<GameObject> gameObjects = new ArraySet<>(32);

    /**
     * Collection of components.
     */
    private final ArraySet<PhysicsComponent> physicsComponents = new ArraySet<>(30);
    private final ArraySet<TransformComponent> transformComponents = new ArraySet<>(20);
    private final ArraySet<InputComponent> inputComponents = new ArraySet<>(8);
    private final ArrayList<RendererComponent> rendererComponents = new ArrayList<>(16);
    private final ArraySet<AnimationComponent> animationComponents = new ArraySet<>(1);
    private final ArraySet<BehaviourComponent> behaviourComponents = new ArraySet<>(4);

    /**
     * Store the assets already uploaded.
     */
    private final HashMap<String, Pixmap> images = new HashMap<>(40);
    private final HashMap<String, Sound> sounds = new HashMap<>(5);
    private final HashMap<String, Music> musics = new HashMap<>(2);

    /**
     * Camera controlling the viewport and rendering of the scene.
     */
    protected CameraComponent cameraComponent;

    /**
     * List of touch events collected from the input system during the current frame.
     */
    private List<Input.TouchEvent> touchEvents;

    /**
     * Indicates whether the scene is currently paused. Physics and updates are skipped when true.
     */
    private boolean isPaused = false;

    /**
     * Physics world that simulates rigid bodies and collisions.
     */
    private World world;

    /**
     * Manages collision events in the physics world.
     */
    private ContactManager contactManager;

    /**
     * If true, the rendererComponents list needs to be sorted by layer.
     */
    private boolean needsLayerSort = false;

    /**
     * The next Scene to load, applied at the start of the update cycle.
     */
    private Scene pendingScene = null;

    /**
     * Background music currently playing in the scene.
     */
    private Music backgroundMusic;

    /**
     * Flag indicating if music playback is enabled.
     */
    private boolean musicEnabled = true;

    public Scene(Game game) {
        super(game);
    }

    /**
     * Called once when the screen becomes active for the first time.
     */
    @Override
    public void beginPlay() {
        contactManager = new ContactManager();

        world = new World(DEFAULT_GRAVITY_X, DEFAULT_GRAVITY_Y);
        world.setContactListener(contactManager);

        // Create GameObject for camera
        GameObject cameraGO = createGameObject(0f, 0f);
        cameraComponent = cameraGO.addComponent(CameraComponent.class);
        cameraComponent.setBounds(0f, 1000f, 0f, 1000f);

        cameraGO.initializeComponents();
    }

    /**
     * Called every frame
     */
    @Override
    public void update(float deltaTime) {
        if (pendingScene != null) {
            game.setScreen(pendingScene);
            pendingScene = null;
            return;
        }

        modifyScene();

        // Detection touch event
        touchEvents = game.getInput().getTouchEvents();
        for (int i = 0; i < touchEvents.size(); i++) {
            Input.TouchEvent touchEvent = touchEvents.get(i);

            for (int j = 0; j < inputComponents.size(); j++) {
                inputComponents.valueAt(j).process(touchEvent);
            }
        }

        // If the game is paused, the physics, overlaps and animation are stopped
        if (isPaused) return;

        // Apply physics simulation
        world.step(deltaTime, VELOCITY_ITERATIONS, POSITION_ITERATIONS, PARTICLE_ITERATIONS);

        // Process physics simulation
        for (int i = 0; i < physicsComponents.size(); i++)
            physicsComponents.valueAt(i).update(deltaTime);

        // Detection begin overlap
        contactManager.forEachBeginCollision(collision -> {
            GameObject gameObjectA = collision.getA().getOwner();
            GameObject gameObjectB = collision.getB().getOwner();

            if (gameObjectA != null && gameObjectA.hasComponent(ComponentType.BEHAVIOR)) {
                BehaviourComponent behaviourComponent = (BehaviourComponent) gameObjectA.getComponent(ComponentType.BEHAVIOR);
                behaviourComponent.onBeginOverlap(collision.getB());
            }

            if (gameObjectB != null && gameObjectB.hasComponent(ComponentType.BEHAVIOR)) {
                BehaviourComponent behaviourComponent = (BehaviourComponent) gameObjectB.getComponent(ComponentType.BEHAVIOR);
                behaviourComponent.onBeginOverlap(collision.getA());
            }
        });

        // Detection end overlap
        contactManager.forEachEndCollision(collision -> {
            GameObject gameObjectA = collision.getA().getOwner();
            GameObject gameObjectB = collision.getB().getOwner();

            if (gameObjectA != null && gameObjectA.hasComponent(ComponentType.BEHAVIOR)) {
                BehaviourComponent behaviourComponent = (BehaviourComponent) gameObjectA.getComponent(ComponentType.BEHAVIOR);
                behaviourComponent.onEndOverlap(collision.getB());
            }

            if (gameObjectB != null && gameObjectB.hasComponent(ComponentType.BEHAVIOR)) {
                BehaviourComponent behaviourComponent = (BehaviourComponent) gameObjectB.getComponent(ComponentType.BEHAVIOR);
                behaviourComponent.onEndOverlap(collision.getA());
            }
        });

        // Process behaviour components
        for (int i = 0; i < behaviourComponents.size(); i++)
            behaviourComponents.valueAt(i).update(deltaTime);

        // Process animation component
        for (int i = 0; i < animationComponents.size(); i++)
            animationComponents.valueAt(i).update(deltaTime);
    }

    /**
     * Renders all graphics components in the scene.
     */
    @Override
    public void present(float deltaTime) {
        Graphics graphics = game.getGraphics();

        graphics.clear(Color.TRANSPARENT);

        // Sort RenderComponent by Layer only when needed
        if (needsLayerSort) {
            rendererComponents.sort(Comparator.comparingInt(RendererComponent::getLayer));
            needsLayerSort = false;
        }

        // Render world with camera
        graphics.saveCanvas();
        cameraComponent.render(graphics);

        // Render each component
        for (int i = 0; i < rendererComponents.size(); i++) {
            if (!rendererComponents.get(i).isUIElement())
                rendererComponents.get(i).render(deltaTime, graphics);
        }

        if (DEBUG_MODE) {
            showAllColliders(graphics);
            FPSCounter.logFPS();
        }

        graphics.restoreCanvas();

        // Render UI
        for (int i = 0; i < rendererComponents.size(); i++) {
            if (rendererComponents.get(i).isUIElement())
                rendererComponents.get(i).render(deltaTime, graphics);
        }
    }

    /**
     * Called when the scene is paused.
     */
    @Override
    public void pause() {
        isPaused = true;

        if (backgroundMusic != null)
            backgroundMusic.pause();
    }

    /**
     * Called when the scene resume from a paused state.
     */
    @Override
    public void resume() {
        isPaused = false;

        if (backgroundMusic != null && musicEnabled)
            backgroundMusic.play();
    }

    /**
     * Releases all resources.
     */
    @Override
    public void dispose() {
        pendingScene = null;

        for (GameObject gameObject : gameObjects)
            gameObject.destroy();

        for (PendingGameObject gameObject : pendingGameObjects)
            gameObject.gameObject.destroy();

        world.delete();

        physicsComponents.clear();
        transformComponents.clear();
        inputComponents.clear();
        rendererComponents.clear();
        animationComponents.clear();
        behaviourComponents.clear();

        for (Music music : musics.values())
            music.dispose();

        for (Sound sound : sounds.values())
            sound.dispose();

        for (Pixmap image : images.values())
            image.dispose();

        musics.clear();
        sounds.clear();
        images.clear();
    }

    /**
     * Returns whether the game is currently paused.
     *
     * @return true if the game is paused, false otherwise
     */
    public boolean isPaused() {
        return isPaused;
    }

    /**
     * Sets the paused state of the game.
     *
     * @param paused true to pause the game, false to resume it
     */
    public void setPaused(boolean paused) {
        this.isPaused = paused;
    }

    /**
     * Create static colliders at the edges of the world so that the player and other bodies cannot exit.
     *
     * @param worldWidth  world width (in world units)
     * @param worldHeight world height (in world units)
     * @param thickness   collider thickness
     */
    public void createWorldBorders(float worldWidth, float worldHeight, float thickness) {
        GameObject topGO = createGameObject(worldWidth / 2f, worldHeight + thickness / 2f);
        RigidBody topRigidBody = topGO.addComponent(RigidBody.class);
        topRigidBody.setType(BodyType.STATIC);
        topRigidBody.addCollider(BoxCollider.create(worldWidth, thickness, 0.5f, 0.5f));

        GameObject bottomGO = createGameObject(worldWidth / 2f, -thickness / 2f);
        RigidBody bottomRigidBody = bottomGO.addComponent(RigidBody.class);
        bottomRigidBody.setType(BodyType.STATIC);
        bottomRigidBody.addCollider(BoxCollider.create(worldWidth, thickness, 0.5f, 0.5f));

        GameObject leftGO = createGameObject(-thickness / 2f, worldHeight / 2f);
        RigidBody leftRigidBody = leftGO.addComponent(RigidBody.class);
        leftRigidBody.setType(BodyType.STATIC);
        leftRigidBody.addCollider(BoxCollider.create(thickness, worldHeight, 0.5f, 0.5f));

        GameObject rightGO = createGameObject(worldWidth + thickness / 2f, worldHeight / 2f);
        RigidBody rightRigidBody = rightGO.addComponent(RigidBody.class);
        rightRigidBody.setType(BodyType.STATIC);
        rightRigidBody.addCollider(BoxCollider.create(thickness, worldHeight, 0.5f, 0.5f));
    }

    /**
     * Create a new GameObject at the specified position (x, y) with the specified rotation angle.
     *
     * @param x     the x-coordinate of the GameObject
     * @param y     the y-coordinate of the GameObject
     * @param angle the initial rotation angle of the GameObject
     */
    public final GameObject createGameObject(float x, float y, float angle) {
        GameObject gameObject = gameObjectPools.acquire();
        gameObject.setTransform(x, y, angle);

        pendingGameObjects.add(new PendingGameObject(gameObject, true));

        return gameObject;
    }

    /**
     * Create a new GameObject at the specified position (x,y) with a rotation angle of 0.0.
     *
     * @param x the x-coordinate of the GameObject
     * @param y the y-coordinate of the GameObject
     */
    public final GameObject createGameObject(float x, float y) {
        return createGameObject(x, y, 0);
    }

    /**
     * Create a new GameObject at the origin (0.0, 0.0) with a rotation angle of 0.0.
     */
    public final GameObject createGameObject() {
        return createGameObject(0f, 0f, 0f);
    }

    /**
     * Schedules a GameObject for removal from the scene.
     * Actual removal occurs during the next update cycle.
     *
     * @param gameObject the GameObject to remove
     */
    public final void removeGameObject(GameObject gameObject) {
        if (gameObject == null)
            return;

        pendingGameObjects.add(new PendingGameObject(gameObject, false));
    }

    public synchronized void setGravity(float gravityX, float gravityY) {
        world.setGravity(gravityX, gravityY);
    }

    /**
     * Applies pending GameObject additions and removals, updating component collections.
     */
    private void modifyScene() {
        for (int i = 0; i < pendingGameObjects.size(); i++) {
            PendingGameObject pendingGameObject = pendingGameObjects.get(i);

            if (pendingGameObject.isAdded) {
                if (!gameObjects.add(pendingGameObject.gameObject))
                    continue;

                for (Component component : pendingGameObject.gameObject.getComponents())
                    addComponentToCollection(component);

                pendingGameObject.gameObject.initializeComponents();

            } else if (gameObjects.remove(pendingGameObject.gameObject)) {
                for (Component component : pendingGameObject.gameObject.getComponents())
                    removeComponentToCollection(component);

                pendingGameObject.gameObject.destroy();
            }
        }

        pendingGameObjects.clear();
    }

    /**
     * Schedules a new scene to be loaded on the next update cycle.
     *
     * @param sceneClass the Scene subclass to load
     */
    public final void loadScene(Class<? extends Scene> sceneClass) {
        if (pendingScene != null)
            return;

        try {
            pendingScene = sceneClass.getConstructor(Game.class).newInstance(game);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load scene: " + sceneClass.getSimpleName(), e);
        }
    }

    /**
     * Adds a component to the appropriate internal collection based on its type.
     *
     * @param component the component to add
     */
    private void addComponentToCollection(Component component) {
        switch (component.type()) {
            case PHYSICS:
                physicsComponents.add((PhysicsComponent) component);
                ((PhysicsComponent) component).setWorld(world);
                break;
            case TRANSFORM:
                transformComponents.add((TransformComponent) component);
                break;
            case INPUT:
                inputComponents.add((InputComponent) component);
                break;
            case ANIMATION:
                animationComponents.add((AnimationComponent) component);
                break;
            case RENDERER:
                rendererComponents.add((RendererComponent) component);
                needsLayerSort = true;
                break;
            case BEHAVIOR:
                behaviourComponents.add((BehaviourComponent) component);
                break;
            default:
                break;
        }
    }

    /**
     * Removes a component from its internal collection based on its type.
     *
     * @param component the component to remove
     */
    private void removeComponentToCollection(Component component) {
        switch (component.type()) {
            case PHYSICS:
                physicsComponents.remove((PhysicsComponent) component);
                break;
            case TRANSFORM:
                transformComponents.remove((TransformComponent) component);
                break;
            case INPUT:
                inputComponents.remove((InputComponent) component);
                break;
            case ANIMATION:
                animationComponents.remove((AnimationComponent) component);
                break;
            case RENDERER:
                rendererComponents.remove((RendererComponent) component);
                needsLayerSort = true;
                break;
            case BEHAVIOR:
                behaviourComponents.remove((BehaviourComponent) component);
                break;
            default:
                break;
        }
    }

    /**
     * Retrieves a Pixmap by name, loading it if not already cached.
     *
     * @param name the asset filename
     * @return the Pixmap
     */
    protected final Pixmap getImage(String name) {
        return images.computeIfAbsent(name, key -> game.getGraphics().newPixmap(key, Graphics.PixmapFormat.ARGB8888));
    }

    /**
     * Retrieves a Sound by name, loading it if not already cached.
     *
     * @param name the asset filename
     * @return the Sound
     */
    protected final Sound getSound(String name) {
        return sounds.computeIfAbsent(name, key -> game.getAudio().newSound(key));
    }

    /**
     * Retrieves Music by name, loading it if not already cached.
     *
     * @param name the asset filename
     * @return the Music
     */
    protected final Music getMusic(String name) {
        return musics.computeIfAbsent(name, key -> game.getAudio().newMusic(key));
    }

    /**
     * Sets the background music to the specified track by name.
     * Loads the music if not already cached.
     *
     * @param name the filename of the music asset
     */
    public final void setBackgroundMusic(String name) {
        this.backgroundMusic = getMusic(name);
        if (this.backgroundMusic == null) {
            throw new IllegalArgumentException("Failed to load background music: " + name);
        }
    }

    /**
     * Plays the currently set background music if music is enabled.
     * Does nothing if no background music is set.
     */
    public final void playBackgroundMusic() {
        if (backgroundMusic != null && musicEnabled)
            backgroundMusic.play();
    }

    /**
     * Pauses the currently playing background music.
     * Does nothing if no background music is set.
     */
    public final void pauseBackgroundMusic() {
        if (backgroundMusic != null) {
            backgroundMusic.pause();
            musicEnabled = false;
        }
    }

    /**
     * Sets the volume of the background music.
     * The value is clamped between 0.0 (mute) and 1.0 (maximum volume).
     *
     * @param volume the desired volume level
     */
    public final void setBackgroundMusicVolume(float volume) {
        if (backgroundMusic != null)
            backgroundMusic.setVolume(Math.max(0f, Math.min(1f, volume)));
    }

    /**
     * Enables or disables looping for the background music.
     *
     * @param looping true to loop the music continuously, false otherwise
     */
    public final void setLoopingBackgroundMusic(boolean looping) {
        if (backgroundMusic != null)
            backgroundMusic.setLooping(looping);
    }

    public final void setMusicEnabled(boolean enabled) {
        musicEnabled = enabled;
    }

    /**
     * Returns whether background music playback is currently enabled.
     *
     * @return true if music is enabled, false otherwise
     */
    public final boolean isBackgroundMusicEnabled() {
        return musicEnabled;
    }

    /**
     * Toggles the enabled state of background music.
     * If toggled off while music is playing, it pauses the playback.
     */
    public void toggleBackgroundMusic() {
        this.musicEnabled = !musicEnabled;
    }

    /**
     * Draws all colliders present in the scene for debugging purposes.
     */
    protected void showAllColliders(Graphics graphics) {
        for (int i = 0; i < physicsComponents.size(); i++) {
            physicsComponents.valueAt(i).drawDebugColliders(graphics);
        }
    }

    /**
     * Helper class representing a pending operation (add/remove) on a GameObject.
     */
    private static class PendingGameObject {
        GameObject gameObject;
        boolean isAdded;

        PendingGameObject(GameObject gameObject, boolean isAdded) {
            this.gameObject = gameObject;
            this.isAdded = isAdded;
        }
    }
}