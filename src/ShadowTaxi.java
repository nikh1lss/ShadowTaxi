import bagel.*;

import java.util.Properties;

public class ShadowTaxi extends AbstractGame {

    private enum GameState { HOME, PLAYER_INFO, GAMEPLAY, GAME_END }

    private final Properties GAME_PROPS;
    private final Properties MESSAGE_PROPS;

    private GameState state;
    private HomeScreen homeScreen;
    private GamePlayScreen gamePlayScreen;
    private PlayerInfoScreen playerInfoScreen;
    private GameEndScreen gameEndScreen;

    public ShadowTaxi(Properties gameProps, Properties messageProps) {
        super(
                Integer.parseInt(gameProps.getProperty("window.width")),
                Integer.parseInt(gameProps.getProperty("window.height")),
                messageProps.getProperty("home.title"));

        this.GAME_PROPS = gameProps;
        this.MESSAGE_PROPS = messageProps;

        state = GameState.HOME;
        homeScreen = new HomeScreen(GAME_PROPS, MESSAGE_PROPS);
    }

    /**
     * Render the relevant screen based on the keyboard input given by the user and the status of
     * the game play.
     *
     * @param input The current mouse/keyboard input.
     */
    @Override
    protected void update(Input input) {
        if (input.wasPressed(Keys.ESCAPE)) {
            Window.close();
        }

        switch (state) {
            case HOME:
                if (homeScreen.update(input)) {
                    playerInfoScreen = new PlayerInfoScreen(GAME_PROPS, MESSAGE_PROPS);
                    state = GameState.PLAYER_INFO;
                }
                break;

            case PLAYER_INFO:
                if (playerInfoScreen.update(input)) {
                    gamePlayScreen =
                            new GamePlayScreen(
                                    GAME_PROPS, MESSAGE_PROPS, playerInfoScreen.getPlayerName());
                    playerInfoScreen = null;
                    state = GameState.GAMEPLAY;
                }
                break;

            case GAMEPLAY:
                if (gamePlayScreen.update(input)) {
                    boolean isWon = gamePlayScreen.isLevelCompleted();
                    gameEndScreen = new GameEndScreen(GAME_PROPS, MESSAGE_PROPS);
                    gameEndScreen.setIsWon(isWon);
                    gamePlayScreen = null;
                    state = GameState.GAME_END;
                }
                break;

            case GAME_END:
                if (gameEndScreen.update(input)) {
                    gameEndScreen = null;
                    homeScreen = new HomeScreen(GAME_PROPS, MESSAGE_PROPS);
                    state = GameState.HOME;
                }
                break;
        }
    }

    public static void main(String[] args) {
        Properties game_props = IOUtils.readPropertiesFile("res/app.properties");
        Properties message_props = IOUtils.readPropertiesFile("res/message_en.properties");
        ShadowTaxi game = new ShadowTaxi(game_props, message_props);
        game.run();
    }
}
