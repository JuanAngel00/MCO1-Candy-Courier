import java.util.ArrayList;
import java.util.Scanner;

/**
 * Candy Courier - CCPROG3 Machine Project (MCO1)
 *
 * The Game class runs the console version of Candy Courier. It owns the
 * World and the Player, shows the menus, reads the player's input and
 * gives text feedback for every action.
 */
public class Game {

    /** The world the player travels in. */
    private World world;

    /** The player (Candy Courier). */
    private Player player;

    /** The current day number. */
    private int day;

    /** Reads the player's input from the console. */
    private Scanner sc;

    /** Whether the game is still running. */
    private boolean isRunning;

    /** The candy types in the game, used by Search Candies. */
    private final String[] CANDY_TYPES = {"Candy Corn", "Candy Cane", "Gummy", "Lollipop",
                                          "Marshmallow", "Pastillas", "Yema", "Polvoron"};

    /** The flavors in the game, used by Search Candies. */
    private final String[] FLAVORS = {"Ube", "Mango", "Macapuno", "Pandan", "Tablea", "Jackfruit", "Durian"};

    /**
     * Creates a new game on day 1 with a fresh world. The player is created
     * once the player's name is entered in run().
     */
    public Game() {
        this.world = new World();
        this.day = 1;
        this.sc = new Scanner(System.in);
        this.isRunning = true;
    }

    /**
     * Starts the game in the console: asks for the player's name, then shows
     * the main menu until the player quits or the game ends.
     */
    public void run() {
        System.out.println("=====================================");
        System.out.println("         WELCOME TO CANDY COURIER    ");
        System.out.println("=====================================");
        String name = prompt("Enter your name: ");
        while (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            name = prompt("Enter your name: ");
        }
        run(name);
    }

    /**
     * Starts the game with a name that was already entered (for example, on
     * the GUI start screen), then shows the main menu until the player quits
     * or the game ends.
     *
     * @param name the player's name
     */
    public void run(String name) {
        player = new Player(name, world.getHomeRow(), world.getHomeCol());
        System.out.println("Welcome, " + name + "! You start at your home in the center of the world.");

        while (isRunning) {
            System.out.println();
            System.out.println("************ DAY " + day + " ************");
            world.display(player);
            showMainMenu();
            String choice = prompt("Choose an option: ");
            switch (choice) {
                case "1": travel(); break;
                case "2": searchCandies(); break;
                case "3": viewOrders(); break;
                case "4": viewInventory(); break;
                case "5": viewPlayerInfo(); break;
                case "6": quitGame(); break;
                default: System.out.println("Invalid option. Please enter a number from 1 to 6.");
            }
        }
        sc.close();
    }

    /**
     * Returns the current day number.
     *
     * @return the day number
     */
    public int getDay() {
        return day;
    }

    /**
     * Starts a new game for the GUI: creates the player at home on day 1.
     *
     * @param name the player's name
     */
    public void startGame(String name) {
        player = new Player(name, world.getHomeRow(), world.getHomeCol());
    }

    /**
     * Moves the player one step, if the move is allowed.
     *
     * @param dRow the change in row (-1, 0 or 1)
     * @param dCol the change in column (-1, 0 or 1)
     * @return null if the player moved, or a message saying why the move is not allowed
     */
    public String movePlayer(int dRow, int dCol) {
        boolean diagonal = dRow != 0 && dCol != 0;
        if (diagonal && !player.canMoveDiagonally()) {
            return "You can't move diagonally yet. It unlocks at 3-star rank.";
        }
        int newRow = player.getRow() + dRow;
        int newCol = player.getCol() + dCol;
        if (!world.isAccessible(newRow, newCol)) {
            return "You can't move there. That is the border of the world.";
        }
        player.move(dRow, dCol);
        return null;
    }

    /**
     * Returns the factory the player is standing on.
     *
     * @return the factory, or null if the player is not on a factory
     */
    public Factory getFactoryHere() {
        return world.getFactoryAt(player.getRow(), player.getCol());
    }

    /**
     * Returns the house the player is standing on.
     *
     * @return the house, or null if the player is not on a house
     */
    public House getHouseHere() {
        return world.getHouseAt(player.getRow(), player.getCol());
    }

    /**
     * Checks whether the player is standing on home.
     *
     * @return true if the player is at home
     */
    public boolean isAtHome() {
        return world.isHome(player.getRow(), player.getCol());
    }

    /**
     * Picks up one candy from a factory's production grid.
     *
     * @param f the factory
     * @param r the row of the slot
     * @param c the column of the slot
     * @return a message describing what happened
     */
    public String pickUpCandy(Factory f, int r, int c) {
        if (player.getInventory().isFull()) {
            return "You don't have enough space in your inventory. Discard some candies first.";
        }
        Candy candy = f.getCandyAt(r, c);
        if (candy == null) {
            return "That slot is empty.";
        }
        if (player.pickUpFrom(f, r, c)) {
            return "You picked up " + candy + ".";
        }
        return "You could not pick up that candy.";
    }

    /**
     * Delivers an order to a house, if the player has the candies for it.
     * Applies any rank up earned from the delivery.
     *
     * @param h the house to deliver to
     * @return a message describing what happened, including any rank up
     */
    public String deliverOrder(House h) {
        if (h.isDelivered()) {
            return h.getName() + " has already received its order.";
        }
        if (!h.canBeFilledBy(player.getInventory())) {
            return "You do not have enough candy to make this delivery.";
        }
        int oldRank = player.getRank();
        if (!player.deliverTo(h)) {
            return "The delivery to " + h.getName() + " failed.";
        }
        String message = "Successfully delivered order to " + h.getName() + "! You earned "
                + h.getXPReward() + " XP. (Total XP: " + player.getXP() + ")";
        String rankUp = applyRankUp(oldRank);
        if (!rankUp.isEmpty()) {
            message = message + "\n\n" + rankUp;
        }
        return message;
    }

    /**
     * Ends the day: every factory is restocked and the day number goes up.
     */
    public void endDay() {
        world.refreshFactories();
        day++;
    }

    /**
     * Checks whether the game is complete: the player is 5-star and every
     * house has received its order.
     *
     * @return true if the game is complete
     */
    public boolean isGameComplete() {
        return player.getRank() >= 5 && world.allDelivered();
    }

    /**
     * Applies everything unlocked by a rank up: a bigger world, bigger
     * factory grids, more inventory space and diagonal movement. A factory
     * that becomes reachable because of the rank up starts with a full grid,
     * while factories that were already reachable keep their new slots
     * empty until the next day.
     *
     * @param oldRank the player's rank before gaining XP
     * @return a message describing what was unlocked, or "" if there was no rank up
     */
    private String applyRankUp(int oldRank) {
        int newRank = player.getRank();
        if (newRank <= oldRank) {
            return "";
        }
        String message = "RANK UP! You are now a " + newRank + "-star courier!";
        if (newRank < 5) {
            ArrayList<Factory> before = world.getActiveFactories();
            world.setSize(player.getWorldSize());
            world.expandFactoryGrids(player.getGridSize());
            for (Factory f : world.getActiveFactories()) {
                if (!before.contains(f)) {
                    f.refresh();
                }
            }
            message = message + "\n- The world expanded to " + player.getWorldSize() + "x"
                    + player.getWorldSize() + "."
                    + "\n- Factory grids expanded to " + player.getGridSize() + "x"
                    + player.getGridSize() + "."
                    + "\n- You can now carry up to " + player.getMaxCandies() + " candies.";
            if (newRank >= 3 && oldRank < 3) {
                message = message + "\n- You can now move diagonally!";
            }
        }
        return message;
    }

    /**
     * Returns the world of this game.
     *
     * @return the world
     */
    public World getWorld() {
        return world;
    }

    /**
     * Returns the player of this game.
     *
     * @return the player, or null if the game has not started yet
     */
    public Player getPlayer() {
        return player;
    }

    /**
     * Displays the main menu options.
     */
    private void showMainMenu() {
        System.out.println("---------- MAIN MENU ----------");
        System.out.println("[1] Travel");
        System.out.println("[2] Search Candies");
        System.out.println("[3] View Orders");
        System.out.println("[4] View Inventory");
        System.out.println("[5] View Player Info");
        System.out.println("[6] Quit Game");
    }

    /**
     * Travel mode: the player moves around the world one step at a time.
     * Landing on a factory, house or home triggers its event.
     */
    private void travel() {
        boolean traveling = true;
        while (traveling && isRunning) {
            System.out.println();
            world.display(player);
            System.out.println("---------- TRAVEL ----------");
            System.out.println("[W] Up   [S] Down   [A] Left   [D] Right");
            if (player.canMoveDiagonally()) {
                System.out.println("[Q] Up-Left   [E] Up-Right   [Z] Down-Left   [C] Down-Right");
            }
            System.out.println("[X] Exit travel mode");
            String choice = prompt("Move: ").toUpperCase();

            if (choice.equals("X")) {
                traveling = false;
                System.out.println("You left travel mode.");
            } else if (moveFromInput(choice)) {
                int r = player.getRow();
                int c = player.getCol();
                Factory f = world.getFactoryAt(r, c);
                House h = world.getHouseAt(r, c);
                if (f != null) {
                    visitFactory(f);
                } else if (h != null) {
                    visitHouse(h);
                } else if (world.isHome(r, c)) {
                    visitHome();
                }
            }
        }
    }

    /**
     * Moves the player based on the input, if the move is valid.
     *
     * @param choice the direction key entered (W, A, S, D, or Q, E, Z, C for diagonals)
     * @return true if the player moved, false if the input or the move was invalid
     */
    private boolean moveFromInput(String choice) {
        int dRow = 0;
        int dCol = 0;
        String direction;
        boolean diagonal = false;

        switch (choice) {
            case "W": dRow = -1; direction = "up"; break;
            case "S": dRow = 1; direction = "down"; break;
            case "A": dCol = -1; direction = "left"; break;
            case "D": dCol = 1; direction = "right"; break;
            case "Q": dRow = -1; dCol = -1; direction = "up-left"; diagonal = true; break;
            case "E": dRow = -1; dCol = 1; direction = "up-right"; diagonal = true; break;
            case "Z": dRow = 1; dCol = -1; direction = "down-left"; diagonal = true; break;
            case "C": dRow = 1; dCol = 1; direction = "down-right"; diagonal = true; break;
            default:
                System.out.println("Invalid input. Use W, A, S, D to move or X to exit.");
                return false;
        }

        if (diagonal && !player.canMoveDiagonally()) {
            System.out.println("You can't move diagonally yet. It unlocks at 3-star rank.");
            return false;
        }

        int newRow = player.getRow() + dRow;
        int newCol = player.getCol() + dCol;
        if (!world.isAccessible(newRow, newCol)) {
            System.out.println("You can't move " + direction + ". That is the border of the world.");
            return false;
        }

        player.move(dRow, dCol);
        int offset = world.getOffset();
        System.out.println("You moved " + direction + ". You are now at ("
                + (newRow - offset) + ", " + (newCol - offset) + ").");
        return true;
    }

    /**
     * Event when the player lands on a factory: asks whether to enter, then
     * shows the factory menu.
     *
     * @param f the factory the player is on
     */
    private void visitFactory(Factory f) {
        System.out.println("You arrived at " + f.getName() + ".");
        if (!askYesNo("Do you want to enter " + f.getName() + "?")) {
            System.out.println("You did not enter " + f.getName() + ".");
            return;
        }

        boolean inside = true;
        while (inside) {
            System.out.println();
            System.out.println("---------- " + f.getName().toUpperCase() + " ----------");
            System.out.println("[1] Pick up candy");
            System.out.println("[2] Exit factory");
            String choice = prompt("Choose an option: ");
            if (choice.equals("1")) {
                pickUpCandies(f);
            } else if (choice.equals("2")) {
                inside = false;
                System.out.println("You left " + f.getName() + ".");
            } else {
                System.out.println("Invalid option. Please enter 1 or 2.");
            }
        }
    }

    /**
     * Shows a factory's production grid and lets the player pick up one or more
     * candies by entering their slot coordinates.
     *
     * @param f the factory to pick up from
     */
    private void pickUpCandies(Factory f) {
        System.out.println();
        f.displayProducts();
        System.out.println();
        f.displayGrid();
        Inventory inv = player.getInventory();
        System.out.println("Inventory: " + inv.getCount() + "/" + inv.getCapacity()
                + " (" + inv.getFreeSlots() + " free slots)");

        if (inv.isFull()) {
            System.out.println("You don't have enough space in your inventory. Discard some candies first.");
            return;
        }

        System.out.println("Enter the slots to pick up as row,col separated by spaces (e.g. 0,1 2,3 4,5).");
        System.out.println("Enter ROW r to pick up a whole row, or B to go back.");
        String input = prompt("Slots: ").trim();
        if (input.equalsIgnoreCase("B")) {
            return;
        }

        ArrayList<String> slots = new ArrayList<String>();
        String[] parts = input.split("\\s+");
        if (parts.length == 2 && parts[0].equalsIgnoreCase("ROW")) {
            try {
                int r = Integer.parseInt(parts[1]);
                for (int c = 0; c < f.getGridSize(); c++) {
                    slots.add(r + "," + c);
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid row number.");
                return;
            }
        } else {
            for (String p : parts) {
                slots.add(p);
            }
        }

        ArrayList<Candy> picked = new ArrayList<Candy>();
        for (String s : slots) {
            String[] rc = s.split(",");
            if (rc.length != 2) {
                System.out.println("Skipped \"" + s + "\": use the format row,col.");
                continue;
            }
            int r;
            int c;
            try {
                r = Integer.parseInt(rc[0].trim());
                c = Integer.parseInt(rc[1].trim());
            } catch (NumberFormatException e) {
                System.out.println("Skipped \"" + s + "\": row and column must be numbers.");
                continue;
            }
            if (r < 0 || c < 0 || r >= f.getGridSize() || c >= f.getGridSize()) {
                System.out.println("Skipped (" + r + ", " + c + "): outside the production grid.");
                continue;
            }
            if (inv.isFull()) {
                System.out.println("You don't have enough space in your inventory. Stopped picking up.");
                break;
            }
            Candy candy = f.getCandyAt(r, c);
            if (candy == null) {
                System.out.println("Skipped (" + r + ", " + c + "): that slot is empty.");
                continue;
            }
            if (player.pickUpFrom(f, r, c)) {
                picked.add(candy);
            }
        }

        if (picked.isEmpty()) {
            System.out.println("No candies were picked up.");
        } else {
            System.out.println("You picked up the following candies:");
            for (Candy c : picked) {
                System.out.println("  - " + c);
            }
            System.out.println("Inventory: " + inv.getCount() + "/" + inv.getCapacity());
        }
    }

    /**
     * Event when the player lands on a house: checks whether the order can be
     * delivered and asks the player to confirm the delivery.
     *
     * @param h the house the player is on
     */
    private void visitHouse(House h) {
        if (h.isDelivered()) {
            return;
        }
        System.out.println("You arrived at " + h.getName() + ".");
        h.displayOrder(world.getOffset());

        if (!h.canBeFilledBy(player.getInventory())) {
            System.out.println("You do not have enough candy to make this delivery yet.");
            return;
        }

        if (askYesNo("You have enough candy. Deliver the order to " + h.getName() + "?")) {
            int oldRank = player.getRank();
            if (player.deliverTo(h)) {
                System.out.println("Successfully delivered order to " + h.getName() + "! You earned "
                        + h.getXPReward() + " XP. (Total XP: " + player.getXP() + ")");
                handleRankUp(oldRank);
                checkEndGame();
            } else {
                System.out.println("The delivery to " + h.getName() + " failed.");
            }
        } else {
            System.out.println("You did not deliver to " + h.getName() + ".");
        }
    }

    /**
     * Event when the player lands on home: asks if the player wants to call it a day.
     */
    private void visitHome() {
        System.out.println("You are at your home.");
        if (askYesNo("Are you ready to call it a day?")) {
            nextDay();
        } else {
            System.out.println("You decided to keep working.");
        }
    }

    /**
     * Advances to the next day and triggers the refresh event in all factories.
     */
    private void nextDay() {
        world.refreshFactories();
        day++;
        System.out.println("You rested for the night.");
        System.out.println("Day " + day + " begins! All factories have been restocked with new candies.");
    }

    /**
     * Search Candies: the player chooses a candy and the game lists the factories that produce it.
     */
    private void searchCandies() {
        System.out.println("---------- SEARCH CANDIES ----------");
        for (int i = 0; i < CANDY_TYPES.length; i++) {
            System.out.println("[" + (i + 1) + "] " + CANDY_TYPES[i]);
        }
        int t = readNumber("Choose a candy type: ", 1, CANDY_TYPES.length);
        if (t == -1) {
            return;
        }
        String type = CANDY_TYPES[t - 1];
        String flavor = "";

        if (!type.equals("Candy Corn") && !type.equals("Candy Cane")) {
            System.out.println("[0] Any flavor");
            for (int i = 0; i < FLAVORS.length; i++) {
                System.out.println("[" + (i + 1) + "] " + FLAVORS[i]);
            }
            int fl = readNumber("Choose a flavor: ", 0, FLAVORS.length);
            if (fl == -1) {
                return;
            }
            flavor = (fl == 0) ? "Any" : FLAVORS[fl - 1];
        }

        String label = flavor.isEmpty() ? type : (flavor.equals("Any") ? type + " (any flavor)" : type + " (" + flavor + ")");
        ArrayList<Factory> found = world.searchCandy(type, flavor);
        if (found.isEmpty()) {
            System.out.println("No factory produces " + label + ".");
            return;
        }
        System.out.println(label + " can be found in:");
        int offset = world.getOffset();
        for (Factory f : found) {
            if (world.isAccessible(f.getRow(), f.getCol())) {
                System.out.println("  - " + f.getName() + " at (" + (f.getRow() - offset) + ", "
                        + (f.getCol() - offset) + ")");
            } else {
                System.out.println("  - " + f.getName() + " (not unlocked yet - rank up to reach it)");
            }
        }
    }

    /**
     * View Orders: shows the orders of every house that is accessible in the world.
     */
    private void viewOrders() {
        System.out.println("---------- ORDERS ----------");
        for (House h : world.getActiveHouses()) {
            h.displayOrder(world.getOffset());
        }
    }

    /**
     * View Inventory: shows the inventory and offers the option to discard candies.
     */
    private void viewInventory() {
        boolean viewing = true;
        while (viewing) {
            System.out.println("---------- INVENTORY ----------");
            player.getInventory().display();
            System.out.println("[1] Discard candies");
            System.out.println("[2] Back to main menu");
            String choice = prompt("Choose an option: ");
            if (choice.equals("1")) {
                discardCandies();
            } else if (choice.equals("2")) {
                viewing = false;
            } else {
                System.out.println("Invalid option. Please enter 1 or 2.");
            }
        }
    }

    /**
     * Lets the player discard one or more candies of a chosen kind.
     */
    private void discardCandies() {
        Inventory inv = player.getInventory();
        ArrayList<Candy> distinct = inv.getDistinctCandies();
        if (distinct.isEmpty()) {
            System.out.println("Your inventory is empty. There is nothing to discard.");
            return;
        }
        int g = readNumber("Enter the number of the candy to discard: ", 1, distinct.size());
        if (g == -1) {
            return;
        }
        Candy chosen = distinct.get(g - 1);
        int owned = inv.countMatching(chosen.getType(), chosen.getFlavor());
        int qty = readNumber("How many " + chosen + " to discard (1-" + owned + ")? ", 1, owned);
        if (qty == -1) {
            return;
        }
        int removed = inv.removeMatching(chosen.getType(), chosen.getFlavor(), qty);
        System.out.println("You discarded " + removed + "x " + chosen + ".");
    }

    /**
     * View Player Info: shows the player's stats.
     */
    private void viewPlayerInfo() {
        player.displayInfo(day);
    }

    /**
     * Applies everything unlocked by a rank up: bigger world, bigger factory
     * grids, more inventory space and diagonal movement.
     *
     * @param oldRank the player's rank before gaining XP
     */
    private void handleRankUp(int oldRank) {
        String message = applyRankUp(oldRank);
        if (!message.isEmpty()) {
            System.out.println();
            System.out.println(message);
        }
    }

    /**
     * Checks whether the game is complete (5-star rank and all deliveries done)
     * and ends the game if it is.
     *
     * @return true if the game has ended
     */
    private boolean checkEndGame() {
        if (player.getRank() >= 5 && world.allDelivered()) {
            System.out.println();
            System.out.println("*************************************************");
            System.out.println(" CONGRATULATIONS, " + player.getName() + "!");
            System.out.println(" You delivered every order and became a 5-star courier!");
            System.out.println("*************************************************");
            player.displayInfo(day);
            isRunning = false;
            return true;
        }
        return false;
    }

    /**
     * Quits the game properly and shows the player's final stats.
     */
    private void quitGame() {
        if (askYesNo("Are you sure you want to quit?")) {
            System.out.println("Thanks for playing! Here are your final stats:");
            player.displayInfo(day);
            isRunning = false;
        }
    }

    /**
     * Shows a message and reads one line of input.
     *
     * @param message the message to show
     * @return the line entered, without leading/trailing spaces
     */
    private String prompt(String message) {
        System.out.print(message);
        if (!sc.hasNextLine()) {
            isRunning = false;
            return "6";
        }
        return sc.nextLine().trim();
    }

    /**
     * Asks a yes/no question until the player answers Y or N.
     *
     * @param question the question to ask
     * @return true for yes, false for no
     */
    private boolean askYesNo(String question) {
        while (isRunning) {
            String ans = prompt(question + " (Y/N): ").toUpperCase();
            if (ans.equals("Y")) {
                return true;
            } else if (ans.equals("N")) {
                return false;
            }
            System.out.println("Invalid input. Please enter Y or N.");
        }
        return false;
    }

    /**
     * Reads a whole number within a range. Entering B cancels.
     *
     * @param message the message to show
     * @param min     the smallest allowed number
     * @param max     the largest allowed number
     * @return the number entered, or -1 if the player cancelled
     */
    private int readNumber(String message, int min, int max) {
        while (isRunning) {
            String input = prompt(message);
            if (input.equalsIgnoreCase("B")) {
                return -1;
            }
            try {
                int n = Integer.parseInt(input);
                if (n >= min && n <= max) {
                    return n;
                }
            } catch (NumberFormatException e) {
            }
            System.out.println("Invalid input. Enter a number from " + min + " to " + max + " (or B to go back).");
        }
        return -1;
    }
}
