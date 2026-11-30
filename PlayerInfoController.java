import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Candy Courier - CCPROG3 Machine Project (MCO2)
 *
 * PlayerInfoController is the Controller for the player info screen. It
 * reads the Player (the Model) and gives the values to the PlayerInfoScreen
 * (the View) each time the screen is opened.
 */
public class PlayerInfoController implements ActionListener {

    /** The XP needed for each star rank (1-star to 5-star). */
    private static final int[] THRESHOLDS = {100, 500, 1400, 3000, 5500};

    /** The player info screen. */
    private PlayerInfoScreen view;

    /** The window, used to switch screens. */
    private GameWindow window;

    /** The game being played. */
    private Game game;

    /**
     * Creates a controller for the player info screen.
     *
     * @param view   the player info screen
     * @param window the game window
     */
    public PlayerInfoController(PlayerInfoScreen view, GameWindow window) {
        this.view = view;
        this.window = window;
    }

    /**
     * Sets the game whose player is shown. Call this when a new game starts.
     *
     * @param game the current game
     */
    public void setGame(Game game) {
        this.game = game;
    }

    /**
     * Fills the screen with the player's current stats and shows it.
     */
    public void showPlayerInfo() {
        Player p = game.getPlayer();
        int rank = p.getRank();
        int toNext = (rank >= 5) ? -1 : p.getXPToNextRank();
        int pct = 100;
        if (rank < 5) {
            int low = (rank == 0) ? 0 : THRESHOLDS[rank - 1];
            pct = (p.getXP() - low) * 100 / (THRESHOLDS[rank] - low);
        }
        view.setInfo(p.getName(), rank, p.getXP(), toNext, p.getSteps(), game.getDay(), pct);
        view.setPerks(p.getWorldSize(), p.getGridSize(), p.getMaxCandies(), p.canMoveDiagonally());
        window.showScreen(GameWindow.PLAYER_INFO);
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
