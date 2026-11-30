import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

/**
 * Candy Courier - CCPROG3 Machine Project (MCO2)
 *
 * SearchController is the Controller for the Search Candies screen. It reads
 * the chosen candy from the SearchScreen (the View), asks the World (the
 * Model) which factories produce it, and shows the answer.
 */
public class SearchController implements ActionListener {

    /** The candy types in the game. */
    public static final String[] CANDY_TYPES = {"Candy Corn", "Candy Cane", "Gummy", "Lollipop",
                                                "Marshmallow", "Pastillas", "Yema", "Polvoron"};

    /** The flavors in the game. */
    public static final String[] FLAVORS = {"Ube", "Mango", "Macapuno", "Pandan", "Tablea",
                                            "Jackfruit", "Durian"};

    /** The search screen. */
    private SearchScreen view;

    /** The window, used to switch screens. */
    private GameWindow window;

    /** The game being played. */
    private Game game;

    /**
     * Creates a controller for the search screen.
     *
     * @param view   the search screen
     * @param window the game window
     */
    public SearchController(SearchScreen view, GameWindow window) {
        this.view = view;
        this.window = window;
    }

    /**
     * Sets the game whose world is searched. Call this when a new game starts.
     *
     * @param game the current game
     */
    public void setGame(Game game) {
        this.game = game;
    }

    /**
     * Resets the screen and shows it.
     */
    public void showSearch() {
        view.getTypeBox().setSelectedIndex(0);
        view.setFlavorEnabled(false);
        view.setResults(" ", new ArrayList<String>());
        window.showScreen(GameWindow.SEARCH);
    }

    /**
     * Handles the Search and Back buttons, and enables the flavor
     * drop-down only for candy types that have flavors.
     *
     * @param e the event
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();
        if (source == view.getTypeBox()) {
            view.setFlavorEnabled(hasFlavor(view.getSelectedType()));
        } else if (source == view.getSearchButton()) {
            search();
        } else if (source == view.getBackButton()) {
            window.showScreen(GameWindow.GAME);
        }
    }

    /**
     * Checks whether a candy type comes in flavors.
     *
     * @param type the candy type
     * @return true if the type has flavors
     */
    private boolean hasFlavor(String type) {
        return !type.equals("Candy Corn") && !type.equals("Candy Cane");
    }

    /**
     * Searches the world for the chosen candy and shows the factories found.
     */
    private void search() {
        World world = game.getWorld();
        String type = view.getSelectedType();
        String flavor = "";
        if (hasFlavor(type)) {
            int i = view.getSelectedFlavorIndex();
            flavor = (i == 0) ? "Any" : FLAVORS[i - 1];
        }

        String label = flavor.isEmpty() ? type
                : (flavor.equals("Any") ? type + " (any flavor)" : type + " (" + flavor + ")");
        ArrayList<Factory> found = world.searchCandy(type, flavor);
        ArrayList<String> lines = new ArrayList<String>();
        int offset = world.getOffset();
        for (Factory f : found) {
            if (world.isAccessible(f.getRow(), f.getCol())) {
                lines.add(f.getName() + " at (" + (f.getRow() - offset) + ", "
                        + (f.getCol() - offset) + ")");
            } else {
                lines.add(f.getName() + " (not unlocked yet - rank up to reach it)");
            }
        }
        if (found.isEmpty()) {
            view.setResults("No factory produces " + label + ".", lines);
        } else {
            view.setResults(label + " can be found in:", lines);
        }
    }
}
