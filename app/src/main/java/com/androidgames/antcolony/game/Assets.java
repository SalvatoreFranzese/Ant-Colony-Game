package com.androidgames.antcolony.game;

/**
 * Utility class that contains all the asset paths used in the game.
 *
 * @author Salvatore Franzese
 * @version 1.0
 */
public final class Assets {

    private Assets() {
    }

    /*
     * =====================
     * FONT
     * =====================
     */

    public static final String FONT_GAME = "fonts/Anton-Regular.ttf";

    /*
     * =====================
     * TUTORIAL
     * =====================
     */

    public static final String TUTORIAL_STEP_0 = "graphics/tutorial/tutorial-0.png";
    public static final String TUTORIAL_STEP_1 = "graphics/tutorial/controller-tutorial-1.png";
    public static final String TUTORIAL_STEP_2 = "graphics/tutorial/action-tutorial-2.png";
    public static final String TUTORIAL_STEP_3 = "graphics/tutorial/counters-tutorial-3.png";
    public static final String TUTORIAL_STEP_4 = "graphics/tutorial/level-ant-nest-4.png";
    public static final String TUTORIAL_STEP_5 = "graphics/tutorial/timer-tutorrial-5.png";
    public static final String TUTORIAL_STEP_6 = "graphics/tutorial/pause-zoom-tutorial-6.png";

    /*
     * =====================
     * BACKGROUNDS
     * =====================
     */

    public static final String BACKGROUND_MENU = "graphics/background/background-menu.png";
    public static final String BACKGROUND_CREDITS = "graphics/background/background-credits.png";
    public static final String BACKGROUND_LEVEL_1 = "graphics/background/level.png";
    public static final String BACKGROUND_SHADOW_50 = "graphics/background/background-shadow-50%.png";
    public static final String BACKGROUND_SHADOW_65 = "graphics/background/background-shadow-65%.png";
    public static final String BACKGROUND_SHADOW_80 = "graphics/background/background-shadow-80%.png";

    /*
     * =====================
     * SPRITES
     * =====================
     */

    public static final String LOGO = "graphics/logo.png";
    public static final String ANT_NEST_SPRITE = "graphics/nest.png";
    public static final String SPRITE_ANT = "graphics/ant/ant-walk-flat.png";
    public static final int SPRITE_ANT_COLS = 62;
    public static final int SPRITE_ANT_ROWS = 1;
    public static final String SPRITE_FRUIT = "graphics/food/fruits.png";
    public static final int SPRITE_FRUIT_COLS = 4;
    public static final int SPRITE_FRUIT_ROWS = 3;
    public static final String TOXIC_BARREL = "graphics/object/toxic-barel.png";

    /*
     * =====================
     * UI - PANELS
     * =====================
     */

    public static final String PANEL_INFO = "graphics/backs/info.png";
    public static final String PANEL_TEXT = "graphics/backs/back.png";
    public static final String PANEL_TIME = "graphics/backs/time.png";
    public static final String PANEL_ANT_COUNT = "graphics/backs/ant-rect.png";
    public static final String PANEL_FOOD_COUNT = "graphics/backs/food-rect.png";

    /*
     * =====================
     * UI - BUTTONS
     * =====================
     */

    public static final String RED_CIRCLE = "graphics/buttons/action/red-circle.png";
    public static final String BUTTON_EMPTY_DEFAULT = "graphics/buttons/button.png";
    public static final String BUTTON_EMPTY_DEFAULT_HOVER = "graphics/buttons/button-hover.png";
    public static final String BUTTON_ADD_ANTS = "graphics/buttons/action/add-ants.png";
    public static final String BUTTON_ADD_ANTS_HOVER = "graphics/buttons/action/add-ants-hover.png";
    public static final String BUTTON_ANT_BOOST = "graphics/buttons/action/ant-boost.png";
    public static final String BUTTON_ANT_BOOST_HOVER = "graphics/buttons/action/ant-boost-hover.png";
    public static final String BUTTON_PAUSE = "graphics/buttons/pause/pause.png";
    public static final String BUTTON_PAUSE_HOVER = "graphics/buttons/pause/pause-hover.png";
    public static final String BUTTON_SOUND_ON = "graphics/buttons/sound/sound-on.png";
    public static final String BUTTON_SOUND_OFF = "graphics/buttons/sound/sound-off.png";
    public static final String BUTTON_ZOOM_IN = "graphics/buttons/zoom/plus.png";
    public static final String BUTTON_ZOOM_OUT = "graphics/buttons/zoom/minus.png";
    public static final String BUTTON_REPEAT = "graphics/buttons/repeat.png";
    public static final String BUTTON_HOME = "graphics/buttons/home.png";

    /*
     * =====================
     * UI - CONTROLS
     * =====================
     */

    public static final String CONTROL_UP = "graphics/buttons/controls/arrow-up-normal.png";
    public static final String CONTROL_UP_HOVER = "graphics/buttons/controls/arrow-up-hover.png";
    public static final String CONTROL_DOWN = "graphics/buttons/controls/arrow-down-normal.png";
    public static final String CONTROL_DOWN_HOVER = "graphics/buttons/controls/arrow-down-hover.png";
    public static final String CONTROL_LEFT = "graphics/buttons/controls/arrow-left-normal.png";
    public static final String CONTROL_LEFT_HOVER = "graphics/buttons/controls/arrow-left-hover.png";
    public static final String CONTROL_RIGHT = "graphics/buttons/controls/arrow-right-normal.png";
    public static final String CONTROL_RIGHT_HOVER = "graphics/buttons/controls/arrow-right-hover.png";

    /*
     * =====================
     * MUSIC / AUDIO
     * =====================
     */

    public static final String MUSIC_BACKGROUND = "audio/background-music.wav";
    public static final String AUDIO_BUTTON = "audio/button-sound.mp3";
    public static final String AUDIO_ANT_DEATH = "audio/ant-death.mp3";
    public static final String AUDIO_GAME_OVER = "audio/game-over.mp3";
}
