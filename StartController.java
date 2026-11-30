import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Candy Courier - CCPROG3 Machine Project (MCO2)
 *
 * StartController is the Controller for the start screen. It listens to the
 * StartScreen's buttons, reads what the player entered from the View, and
 * starts the Game (the Model) when the player clicks Start Game.
 */
public class StartController implements ActionListener {

    /** The start screen this controller listens to. */
    private StartScreen view;

    /** The game window, used to switch screens. */
    private GameWindow window;

    /** Shows the leaderboard when the Leaderboard button is clicked. */
    private LeaderboardController leaderboardController;

    /** Starts a new game when the Start Game button is clicked. */
    private GameController gameController;

    /**
     * Creates a controller for the given start screen.
     *
     * @param view                  the start screen
     * @param window                the game window
     * @param leaderboardController the controller that shows the leaderboard
     * @param gameController        the controller that runs the game
     */
    public StartController(StartScreen view, GameWindow window,
                           LeaderboardController leaderboardController,
                           GameController gameController) {
        this.view = view;
        this.window = window;
        this.leaderboardController = leaderboardController;
        this.gameController = gameController;
    }

    /**
     * Handles clicks on the start screen's buttons. Pressing Enter in the
     * name field works the same as clicking Start Game.
     *
     * @param e the button click
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();

        if (source == view.getStartButton() || source == view.getNameField()) {
            String name = view.getEnteredName();
            if (name.isEmpty()) {
                view.setFeedback("Please enter your name.");
            } else {
                view.setFeedback("");
                gameController.startNewGame(name);
            }
        } else if (source == view.getLeaderboardButton()) {
            view.setFeedback("");
            leaderboardController.showLeaderboard();
        } else if (source == view.getQuitButton()) {
            System.exit(0);
        }
    }
}
