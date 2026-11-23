import java.awt.CardLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;

/**
 * Candy Courier - CCPROG3 Machine Project (MCO2)
 *
 * GameWindow is the game's single window. It holds every screen and uses a
 * CardLayout to show one screen at a time, so moving between screens does
 * not open new windows.
 */
public class GameWindow extends JFrame {

    /** Name of the start screen. */
    public static final String START = "start";

    /** Name of the leaderboard screen. */
    public static final String LEADERBOARD = "leaderboard";

    /** The layout that switches between screens. */
    private CardLayout cardLayout;

    /** The panel that holds all the screens. */
    private JPanel screens;

    /**
     * Creates the game window with no screens yet.
     */
    public GameWindow() {
        super("Candy Courier");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        cardLayout = new CardLayout();
        screens = new JPanel(cardLayout);
        getContentPane().add(screens);
    }

    /**
     * Adds a screen to the window under the given name.
     *
     * @param screen the screen to add
     * @param name   the name used to show the screen later
     */
    public void addScreen(JPanel screen, String name) {
        screens.add(screen, name);
    }

    /**
     * Shows the screen with the given name.
     *
     * @param name the name of the screen to show
     */
    public void showScreen(String name) {
        cardLayout.show(screens, name);
    }
}
