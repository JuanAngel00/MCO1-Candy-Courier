import java.awt.*;
import javax.swing.*;

/**
 * Candy Courier - CCPROG3 Machine Project (MCO2)
 *
 * StartScreen is the View for the game's start screen. It shows the title,
 * asks for the player's name, and has buttons to start the game, view the
 * leaderboard, or quit. Like every View in MVC, it only manages the GUI:
 * it has getters for its components and setters for feedback, and it never
 * updates the model directly.
 */
public class StartScreen extends JPanel {

    /** Game title. */
    private JLabel titleLabel;

    /** Short tagline under the title. */
    private JLabel subtitleLabel;

    /** Label beside the name text field. */
    private JLabel enterNameLabel;

    /** Text field where the player types their name. */
    private JTextField nameField;

    /** Starts a new game with the entered name. */
    private JButton startButton;

    /** Opens the leaderboard screen. */
    private JButton leaderboardButton;

    /** Closes the game. */
    private JButton quitButton;

    /** Shows messages to the player (e.g. "Please enter your name."). */
    private JLabel feedbackLabel;

    /**
     * Builds the start screen and positions all of its components.
     */
    public StartScreen() {
        titleLabel = new JLabel("CANDY COURIER", SwingConstants.CENTER);
        subtitleLabel = new JLabel("Deliver candies. Climb the ranks. Become a 5-star courier!",
                SwingConstants.CENTER);
        enterNameLabel = new JLabel("Enter your name:");
        nameField = new JTextField(15);
        startButton = new JButton("Start Game");
        leaderboardButton = new JButton("Leaderboard");
        quitButton = new JButton("Quit");
        feedbackLabel = new JLabel("", SwingConstants.CENTER);

        setBackground(new Color(255, 240, 246));
        titleLabel.setFont(new Font("Monospaced", Font.BOLD, 40));
        titleLabel.setForeground(new Color(196, 60, 120));
        subtitleLabel.setFont(new Font("Monospaced", Font.ITALIC, 12));
        subtitleLabel.setForeground(new Color(110, 90, 130));
        enterNameLabel.setFont(new Font("Monospaced", Font.BOLD, 15));
        nameField.setFont(new Font("Monospaced", Font.PLAIN, 16));
        styleButton(startButton, new Color(196, 60, 120));
        styleButton(leaderboardButton, new Color(140, 110, 200));
        styleButton(quitButton, new Color(150, 150, 150));
        feedbackLabel.setFont(new Font("Monospaced", Font.PLAIN, 14));
        feedbackLabel.setForeground(new Color(200, 40, 40));

        setPreferredSize(new Dimension(600, 420));
        setLayout(null);

        add(titleLabel);
        add(subtitleLabel);
        add(enterNameLabel);
        add(nameField);
        add(startButton);
        add(leaderboardButton);
        add(quitButton);
        add(feedbackLabel);

        titleLabel.setBounds(50, 50, 500, 50);
        subtitleLabel.setBounds(50, 105, 500, 25);
        enterNameLabel.setBounds(100, 175, 175, 30);
        nameField.setBounds(280, 175, 190, 30);
        startButton.setBounds(200, 235, 200, 40);
        leaderboardButton.setBounds(200, 285, 200, 35);
        quitButton.setBounds(200, 330, 200, 35);
        feedbackLabel.setBounds(50, 375, 500, 25);
    }

    /**
     * Gives a button the screen's flat, colored style.
     *
     * @param button the button to style
     * @param color  the background color of the button
     */
    private void styleButton(JButton button, Color color) {
        button.setFont(new Font("Monospaced", Font.BOLD, 15));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setBorderPainted(false);
    }

    /**
     * Returns the Start Game button.
     *
     * @return the start button
     */
    public JButton getStartButton() {
        return startButton;
    }

    /**
     * Returns the Leaderboard button.
     *
     * @return the leaderboard button
     */
    public JButton getLeaderboardButton() {
        return leaderboardButton;
    }

    /**
     * Returns the Quit button.
     *
     * @return the quit button
     */
    public JButton getQuitButton() {
        return quitButton;
    }

    /**
     * Returns the name text field.
     *
     * @return the name field
     */
    public JTextField getNameField() {
        return nameField;
    }

    /**
     * Returns the name the player typed, without extra spaces.
     *
     * @return the entered name
     */
    public String getEnteredName() {
        return nameField.getText().trim();
    }

    /**
     * Shows a message to the player at the bottom of the screen.
     *
     * @param text the message to show
     */
    public void setFeedback(String text) {
        feedbackLabel.setText(text);
    }
}
