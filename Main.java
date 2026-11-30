import javax.swing.*;

/**
 * Candy Courier - CCPROG3 Machine Project (MCO2)
 *
 * Main is the entry point of the program. It creates the game window, every
 * screen (View), the leaderboard (Model) and every controller, connects the
 * buttons to their controllers, then shows the start screen.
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
        GameScreen gameScreen = new GameScreen();
        FactoryScreen factoryScreen = new FactoryScreen();
        InventoryScreen inventoryScreen = new InventoryScreen();
        OrdersScreen ordersScreen = new OrdersScreen();
        SearchScreen searchScreen = new SearchScreen(SearchController.CANDY_TYPES, SearchController.FLAVORS);
        PlayerInfoScreen playerInfoScreen = new PlayerInfoScreen();
        QuitScreen quitScreen = new QuitScreen();

        window.addScreen(startScreen, GameWindow.START);
        window.addScreen(leaderboardScreen, GameWindow.LEADERBOARD);
        window.addScreen(gameScreen, GameWindow.GAME);
        window.addScreen(factoryScreen, GameWindow.FACTORY);
        window.addScreen(inventoryScreen, GameWindow.INVENTORY);
        window.addScreen(ordersScreen, GameWindow.ORDERS);
        window.addScreen(searchScreen, GameWindow.SEARCH);
        window.addScreen(playerInfoScreen, GameWindow.PLAYER_INFO);
        window.addScreen(quitScreen, GameWindow.QUIT);

        LeaderboardController leaderboardController =
                new LeaderboardController(leaderboard, leaderboardScreen, window);
        FactoryController factoryController = new FactoryController(factoryScreen, window);
        InventoryController inventoryController = new InventoryController(inventoryScreen, window);
        OrdersController ordersController = new OrdersController(ordersScreen, window);
        SearchController searchController = new SearchController(searchScreen, window);
        PlayerInfoController playerInfoController = new PlayerInfoController(playerInfoScreen, window);
        QuitController quitController = new QuitController(quitScreen, window, leaderboard);
        GameController gameController = new GameController(gameScreen, window, factoryController,
                inventoryController, ordersController, searchController, playerInfoController,
                quitController);
        StartController startController =
                new StartController(startScreen, window, leaderboardController, gameController);

        startScreen.getStartButton().addActionListener(startController);
        startScreen.getLeaderboardButton().addActionListener(startController);
        startScreen.getQuitButton().addActionListener(startController);
        startScreen.getNameField().addActionListener(startController);
        leaderboardScreen.getBackButton().addActionListener(leaderboardController);

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (gameScreen.getMoveButton(r, c) != null) {
                    gameScreen.getMoveButton(r, c).addActionListener(gameController);
                }
            }
        }
        gameScreen.getInventoryButton().addActionListener(gameController);
        gameScreen.getOrdersButton().addActionListener(gameController);
        gameScreen.getSearchButton().addActionListener(gameController);
        gameScreen.getPlayerInfoButton().addActionListener(gameController);
        gameScreen.getQuitButton().addActionListener(gameController);

        factoryScreen.getBackButton().addActionListener(factoryController);
        inventoryScreen.getDiscardButton().addActionListener(inventoryController);
        inventoryScreen.getBackButton().addActionListener(inventoryController);
        ordersScreen.getBackButton().addActionListener(ordersController);
        searchScreen.getTypeBox().addActionListener(searchController);
        searchScreen.getSearchButton().addActionListener(searchController);
        searchScreen.getBackButton().addActionListener(searchController);
        playerInfoScreen.getBackButton().addActionListener(playerInfoController);
        quitScreen.getYesButton().addActionListener(quitController);
        quitScreen.getNoButton().addActionListener(quitController);
        quitScreen.getMenuButton().addActionListener(quitController);
        quitScreen.getExitButton().addActionListener(quitController);

        window.pack();
        window.setResizable(false);
        window.setLocationRelativeTo(null);
        window.showScreen(GameWindow.START);
        window.setVisible(true);
    }
}