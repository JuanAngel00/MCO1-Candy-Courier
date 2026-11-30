import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

/**
 * Candy Courier - CCPROG3 Machine Project (MCO2)
 *
 * OrdersController is the Controller for the orders screen. It reads the
 * houses of the World (the Model), gives the OrdersScreen (the View) the
 * data to show, and handles the Back button.
 */
public class OrdersController implements ActionListener {

    /** The orders screen. */
    private OrdersScreen view;

    /** The window, used to switch screens. */
    private GameWindow window;

    /** The game being played. */
    private Game game;

    /**
     * Creates a controller for the orders screen.
     *
     * @param view   the orders screen
     * @param window the game window
     */
    public OrdersController(OrdersScreen view, GameWindow window) {
        this.view = view;
        this.window = window;
    }

    /**
     * Sets the game whose orders are shown. Call this when a new game starts.
     *
     * @param game the current game
     */
    public void setGame(Game game) {
        this.game = game;
    }

    /**
     * Fills the screen with the orders of every accessible house and shows it.
     */
    public void showOrders() {
        World world = game.getWorld();
        int offset = world.getOffset();
        ArrayList<Object[]> rows = new ArrayList<Object[]>();
        for (House h : world.getActiveHouses()) {
            ArrayList<String> items = new ArrayList<String>();
            for (OrderItem item : h.getItems()) {
                items.add(item.toString());
            }
            String location = "at (" + (h.getRow() - offset) + ", " + (h.getCol() - offset) + ")";
            rows.add(new Object[] {h.getName(), location, h.getXPReward(), h.isDelivered(), items});
        }
        view.setOrders(rows);
        window.showScreen(GameWindow.ORDERS);
    }

    /**
     * Handles the Back button.
     *
     * @param e the button click
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == view.getBackButton()) {
            window.showScreen(GameWindow.GAME);
        }
    }
}
