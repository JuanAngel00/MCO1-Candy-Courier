import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

/**
 * Candy Courier - CCPROG3 Machine Project (MCO2)
 *
 * InventoryController is the Controller for the inventory screen. It reads
 * the player's Inventory (the Model), gives the InventoryScreen (the View)
 * the candies to show, and removes the candies the player discards.
 */
public class InventoryController implements ActionListener {

    /** The inventory screen. */
    private InventoryScreen view;

    /** The window, used to switch screens. */
    private GameWindow window;

    /** The game being played. */
    private Game game;

    /**
     * Creates a controller for the inventory screen.
     *
     * @param view   the inventory screen
     * @param window the game window
     */
    public InventoryController(InventoryScreen view, GameWindow window) {
        this.view = view;
        this.window = window;
    }

    /**
     * Sets the game whose inventory is shown. Call this when a new game starts.
     *
     * @param game the current game
     */
    public void setGame(Game game) {
        this.game = game;
    }

    /**
     * Fills the screen with the player's candies and shows it.
     */
    public void showInventory() {
        refresh();
        view.setFeedback(" ");
        window.showScreen(GameWindow.INVENTORY);
    }

    /**
     * Reloads the list of candies from the player's inventory.
     */
    private void refresh() {
        Inventory inv = game.getPlayer().getInventory();
        ArrayList<String> lines = new ArrayList<String>();
        for (int i = 0; i < inv.getCount(); i++) {
            lines.add(inv.getCandy(i).toString());
        }
        view.setCandies(lines, inv.getCapacity());
    }

    /**
     * Handles the Discard Selected and Back buttons.
     *
     * @param e the button click
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();
        if (source == view.getDiscardButton()) {
            discardSelected();
        } else if (source == view.getBackButton()) {
            window.showScreen(GameWindow.GAME);
        }
    }

    /**
     * Discards every selected candy. Candies are removed from the last
     * selected position to the first, so the earlier positions do not shift.
     */
    private void discardSelected() {
        int[] selected = view.getSelectedIndices();
        if (selected.length == 0) {
            view.setFeedback("Select at least one candy to discard.");
            return;
        }
        Inventory inv = game.getPlayer().getInventory();
        for (int i = selected.length - 1; i >= 0; i--) {
            inv.removeCandy(selected[i]);
        }
        refresh();
        view.setFeedback("You discarded " + selected.length + " candies.");
    }
}