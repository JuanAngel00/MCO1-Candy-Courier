import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Candy Courier - CCPROG3 Machine Project (MCO2)
 *
 * QuitController is the Controller for the quit screen. When the player
 * confirms, it records the result on the Leaderboard (the Model) and shows
 * the final stats on the QuitScreen (the View).
 */
public class QuitController implements ActionListener {

    /** The quit screen. */
    private QuitScreen view;

    /** The window, used to switch screens. */
    private GameWindow window;

    /** The leaderboard that receives the player's result. */
    private Leaderboard leaderboard;

    /** The game being quit. */
    private Game game;

    /**
     * Creates a controller for the quit screen.
     *
     * @param view        the quit screen
     * @param window      the game window
     * @param leaderboard the leaderboard to record the result on
     */
    public QuitController(QuitScreen view, GameWindow window, Leaderboard leaderboard) {
        this.view = view;
        this.window = window;
        this.leaderboard = leaderboard;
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
     * Shows the "Are you sure you want to quit?" screen.
     */
    public void showQuit() {
        view.showConfirm();
        window.showScreen(GameWindow.QUIT);
    }

    /**
     * Ends the game: records the result on the leaderboard and shows the
     * final stats. Used both when the player quits and when the game is
     * complete.
     */
    public void finishGame() {
        Player p = game.getPlayer();
        boolean saved = leaderboard.record(p.getName(), p.getRank(), game.getDay(), p.getSteps());
        view.showSummary(p.getName(), p.getRank(), p.getXP(), p.getSteps(), game.getDay(), saved);
        window.showScreen(GameWindow.QUIT);
    }

    /**
     * Handles the quit screen's buttons.
     *
     * @param e the button click
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();
        if (source == view.getYesButton()) {
            finishGame();
        } else if (source == view.getNoButton()) {
            window.showScreen(GameWindow.GAME);
        } else if (source == view.getMenuButton()) {
            window.showScreen(GameWindow.START);
        } else if (source == view.getExitButton()) {
            System.exit(0);
        }
    }
}