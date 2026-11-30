import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Candy Courier - CCPROG3 Machine Project (MCO2)
 *
 * FactoryController is the Controller for the factory screen. It shows a
 * Factory's production grid (the Model) on the FactoryScreen (the View) and
 * picks up the candy the player clicks.
 */
public class FactoryController implements ActionListener {

    /** The factory screen. */
    private FactoryScreen view;

    /** The window, used to switch screens. */
    private GameWindow window;

    /** The game being played. */
    private Game game;

    /** The factory the player is inside. */
    private Factory factory;

    /**
     * Creates a controller for the factory screen.
     *
     * @param view   the factory screen
     * @param window the game window
     */
    public FactoryController(FactoryScreen view, GameWindow window) {
        this.view = view;
        this.window = window;
    }

    /**
     * Sets the game being played. Call this when a new game starts.
     *
     * @param game the current game
     */
    public void setGame(Game game) {
        this.game = game;
    }

    /**
     * Enters a factory: builds its grid and shows the factory screen.
     *
     * @param f the factory to enter
     */
    public void showFactory(Factory f) {
        this.factory = f;
        view.buildGrid(f.getGridSize(), this);
        refresh();
        view.setFeedback(" ");
        window.showScreen(GameWindow.FACTORY);
    }

    /**
     * Reloads every slot and the inventory count.
     */
    private void refresh() {
        int size = factory.getGridSize();
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                Candy candy = factory.getCandyAt(r, c);
                if (candy == null) {
                    view.setSlot(r, c, "", "");
                } else {
                    view.setSlot(r, c, shortName(candy), candy.toString());
                }
            }
        }
        Inventory inv = game.getPlayer().getInventory();
        view.setHeader(factory.getName(), "Inventory: " + inv.getCount() + " / "
                + inv.getCapacity() + " slots used");
    }

    /**
     * Makes a short label for a candy, e.g. "GUM<br>Ube" for Gummy (Ube).
     *
     * @param candy the candy
     * @return the short label
     */
    private String shortName(Candy candy) {
        String type = candy.getType();
        String shortType;
        if (type.equals("Candy Corn")) {
            shortType = "CORN";
        } else if (type.equals("Candy Cane")) {
            shortType = "CANE";
        } else {
            shortType = type.substring(0, 3).toUpperCase();
        }
        String flavor = candy.getFlavor();
        if (flavor == null || flavor.isEmpty()) {
            return shortType;
        }
        return shortType + "<br>" + flavor.substring(0, Math.min(4, flavor.length()));
    }

    /**
     * Handles clicks on the slots and on the Leave Factory button.
     *
     * @param e the button click
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == view.getBackButton()) {
            window.showScreen(GameWindow.GAME);
            return;
        }
        String[] rc = e.getActionCommand().split(",");
        int r = Integer.parseInt(rc[0]);
        int c = Integer.parseInt(rc[1]);
        view.setFeedback(game.pickUpCandy(factory, r, c));
        refresh();
    }
}