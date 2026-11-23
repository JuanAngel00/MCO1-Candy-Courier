import javax.swing.*;

/**
 * Candy Courier - CCPROG3 Machine Project (MCO2)
 *
 * Main is the entry point of the program. It creates the game window, its
 * screens, the leaderboard, and their controllers, then shows the start
 * screen. After the player clicks Start Game, the rest of the game runs in
 * the console (as in MCO1) until more screens are added.
 */
public class Main {

    /** The leaderboard file, in the folder the program is run from. */
    private static final String LEADERBOARD_FILE = "leaderboard.txt";

    /**
     * Opens the Candy Courier start screen.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
        }

        GameWindow window = new GameWindow();

        Leaderboard leaderboard = new Leaderboard(LEADERBOARD_FILE);

        StartScreen startScreen = new StartScreen();
        LeaderboardScreen leaderboardScreen = new LeaderboardScreen();
        window.addScreen(startScreen, GameWindow.START);
        window.addScreen(leaderboardScreen, GameWindow.LEADERBOARD);

        LeaderboardController leaderboardController =
                new LeaderboardController(leaderboard, leaderboardScreen, window);
        StartController startController =
                new StartController(startScreen, window, leaderboardController);

        startScreen.getStartButton().addActionListener(startController);
        startScreen.getLeaderboardButton().addActionListener(startController);
        startScreen.getQuitButton().addActionListener(startController);
        startScreen.getNameField().addActionListener(startController);
        leaderboardScreen.getBackButton().addActionListener(leaderboardController);

        window.pack();
        window.setResizable(false);
        window.setLocationRelativeTo(null);
        window.showScreen(GameWindow.START);
        window.setVisible(true);
    }
}
