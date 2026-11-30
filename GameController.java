import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Candy Courier - CCPROG3 Machine Project (MCO2)
 *
 * GameController is the Controller for the main game screen. It moves the
 * player through the Game (the Model), updates the GameScreen (the View),
 * handles what happens when the player lands on a factory, house or home,
 * and opens the other screens.
 */
public class GameController implements ActionListener {

    /** The main game screen. */
    private GameScreen view;

    /** The window, used to switch screens. */
    private GameWindow window;

    /** The game being played. */
    private Game game;

    /** The controller of the factory screen. */
    private FactoryController factoryController;

    /** The controller of the inventory screen. */
    private InventoryController inventoryController;

    /** The controller of the orders screen. */
    private OrdersController ordersController;

    /** The controller of the search screen. */
    private SearchController searchController;

    /** The controller of the player info screen. */
    private PlayerInfoController playerInfoController;

    /** The controller of the quit screen. */
    private QuitController quitController;

    /**
     * Creates a controller for the main game screen.
     *
     * @param view                 the game screen
     * @param window               the game window
     * @param factoryController    the factory screen's controller
     * @param inventoryController  the inventory screen's controller
     * @param ordersController     the orders screen's controller
     * @param searchController     the search screen's controller
     * @param playerInfoController the player info screen's controller
     * @param quitController       the quit screen's controller
     */
    public GameController(GameScreen view, GameWindow window, FactoryController factoryController,
                          InventoryController inventoryController, OrdersController ordersController,
                          SearchController searchController, PlayerInfoController playerInfoController,
                          QuitController quitController) {
        this.view = view;
        this.window = window;
        this.factoryController = factoryController;
        this.inventoryController = inventoryController;
        this.ordersController = ordersController;
        this.searchController = searchController;
        this.playerInfoController = playerInfoController;
        this.quitController = quitController;
    }

    /**
     * Starts a new game with the given player name and shows the game screen.
     *
     * @param name the player's name
     */
    public void startNewGame(String name) {
        game = new Game();
        game.startGame(name);
        factoryController.setGame(game);
        inventoryController.setGame(game);
        ordersController.setGame(game);
        searchController.setGame(game);
        playerInfoController.setGame(game);
        quitController.setGame(game);
        view.setFeedback("Welcome, " + name + "! You start at your home in the center of the world.");
        showGame();
    }

    /**
     * Redraws the map and status, then shows the game screen.
     */
    public void showGame() {
        refresh();
        window.showScreen(GameWindow.GAME);
    }

    /**
     * Redraws the map and the player's status from the Model.
     */
    private void refresh() {
        World world = game.getWorld();
        Player p = game.getPlayer();
        int size = world.getSize();
        int offset = world.getOffset();
        String[][] cells = new String[size][size];
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                cells[r][c] = tileText(world, p, r + offset, c + offset);
            }
        }
        view.setMap(cells);
        view.setStatus(game.getDay(), p.getName() + " | " + p.getRank() + "-star | " + p.getXP() + " XP",
                "Position: (" + (p.getRow() - offset) + ", " + (p.getCol() - offset) + ")");
        view.setDiagonalEnabled(p.canMoveDiagonally());
    }

    /**
     * Returns the text to show on one tile of the map.
     *
     * @param world the world
     * @param p     the player
     * @param row   the tile's row
     * @param col   the tile's column
     * @return the tile's text
     */
    private String tileText(World world, Player p, int row, int col) {
        if (p.getRow() == row && p.getCol() == col) {
            return "ME";
        }
        if (world.isHome(row, col)) {
            return "HM";
        }
        Location loc = world.getLocationAt(row, col);
        if (loc != null) {
            return loc.getTileText();
        }
        return "";
    }

    /**
     * Handles every button on the game screen.
     *
     * @param e the button click
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();
        if (source == view.getInventoryButton()) {
            inventoryController.showInventory();
        } else if (source == view.getOrdersButton()) {
            ordersController.showOrders();
        } else if (source == view.getSearchButton()) {
            searchController.showSearch();
        } else if (source == view.getPlayerInfoButton()) {
            playerInfoController.showPlayerInfo();
        } else if (source == view.getQuitButton()) {
            quitController.showQuit();
        } else {
            String[] d = e.getActionCommand().split(",");
            move(Integer.parseInt(d[0]), Integer.parseInt(d[1]));
        }
    }

    /**
     * Moves the player, then handles whatever the player landed on.
     *
     * @param dRow the change in row
     * @param dCol the change in column
     */
    private void move(int dRow, int dCol) {
        String error = game.movePlayer(dRow, dCol);
        if (error != null) {
            view.setFeedback(error);
            return;
        }
        view.setFeedback(" ");
        refresh();

        Factory f = game.getFactoryHere();
        House h = game.getHouseHere();
        if (f != null) {
            visitFactory(f);
        } else if (h != null && !h.isDelivered()) {
            visitHouse(h);
        } else if (game.isAtHome()) {
            visitHome();
        }
    }

    /**
     * Event when the player lands on a factory: asks whether to enter it.
     *
     * @param f the factory
     */
    private void visitFactory(Factory f) {
        if (view.askYesNo(f.getName(), "You arrived at " + f.getName() + ". Do you want to enter?")) {
            factoryController.showFactory(f);
        } else {
            view.setFeedback("You did not enter " + f.getName() + ".");
        }
    }

    /**
     * Event when the player lands on a house: shows the order and, if the
     * player has the candies, asks whether to deliver.
     *
     * @param h the house
     */
    private void visitHouse(House h) {
        StringBuilder order = new StringBuilder("You arrived at " + h.getName() + ".\nOrder ("
                + h.getXPReward() + " XP):");
        for (OrderItem item : h.getItems()) {
            order.append("\n  - ").append(item);
        }
        if (!h.canBeFilledBy(game.getPlayer().getInventory())) {
            view.showMessage(h.getName(), order + "\n\nYou do not have enough candy to make this delivery.");
            view.setFeedback("You do not have enough candy to deliver to " + h.getName() + ".");
            return;
        }
        if (!view.askYesNo(h.getName(), order + "\n\nYou have enough candy. Deliver the order?")) {
            view.setFeedback("You did not deliver to " + h.getName() + ".");
            return;
        }
        String result = game.deliverOrder(h);
        refresh();
        view.showMessage("Delivery", result);
        view.setFeedback("Delivered to " + h.getName() + "!");
        if (game.isGameComplete()) {
            view.showMessage("Congratulations!", "Congratulations, " + game.getPlayer().getName()
                    + "!\nYou delivered every order and became a 5-star courier!");
            quitController.finishGame();
        }
    }

    /**
     * Event when the player lands on home: asks whether to end the day.
     */
    private void visitHome() {
        if (view.askYesNo("Home", "You are at your home. Are you ready to call it a day?")) {
            game.endDay();
            refresh();
            view.showMessage("A new day", "You rested for the night.\nDay " + game.getDay()
                    + " begins! All factories have been restocked with new candies.");
            view.setFeedback("Day " + game.getDay() + " begins!");
        } else {
            view.setFeedback("You decided to keep working.");
        }
    }
}