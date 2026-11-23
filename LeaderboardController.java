import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

/**
 * Candy Courier - CCPROG3 Machine Project (MCO2)
 *
 * LeaderboardController is the Controller for the leaderboard screen. It
 * loads the Leaderboard (the Model), gives its entries to the
 * LeaderboardScreen (the View), and handles the Back button.
 */
public class LeaderboardController implements ActionListener {

    /** The leaderboard data. */
    private Leaderboard leaderboard;

    /** The leaderboard screen. */
    private LeaderboardScreen view;

    /** The window, used to switch screens. */
    private GameWindow window;

    /**
     * Creates a controller for the leaderboard screen.
     *
     * @param leaderboard the leaderboard data
     * @param view        the leaderboard screen
     * @param window      the game window
     */
    public LeaderboardController(Leaderboard leaderboard, LeaderboardScreen view, GameWindow window) {
        this.leaderboard = leaderboard;
        this.view = view;
        this.window = window;
    }

    /**
     * Loads the latest leaderboard file, fills the table, and shows the
     * leaderboard screen.
     */
    public void showLeaderboard() {
        leaderboard.load();
        ArrayList<LeaderboardEntry> entries = leaderboard.getEntries();
        ArrayList<Object[]> rows = new ArrayList<Object[]>();
        for (int i = 0; i < entries.size(); i++) {
            LeaderboardEntry e = entries.get(i);
            rows.add(new Object[] {leaderboard.getPosition(i), e.getName(),
                    e.getStars() + "-star", e.getDays(), e.getSteps()});
        }
        view.setRows(rows);
        window.showScreen(GameWindow.LEADERBOARD);
    }

    /**
     * Handles clicks on the leaderboard screen's buttons.
     *
     * @param e the button click
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == view.getBackButton()) {
            window.showScreen(GameWindow.START);
        }
    }
}
