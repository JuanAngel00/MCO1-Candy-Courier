import java.awt.*;
import javax.swing.*;

/**
 * Candy Courier - CCPROG3 Machine Project (MCO2)
 *
 * QuitScreen is the View for quitting. It first asks the player to confirm.
 * After the player confirms, it shows the final stats with buttons to
 * return to the start screen or exit the program. It only manages the GUI.
 */
public class QuitScreen extends JPanel {

    /** Screen title. */
    private JLabel titleLabel;

    /** Message under the title. */
    private JLabel messageLabel;

    /** Final stats shown after quitting. */
    private JLabel[] statLabels;

    /** Note about whether the result was saved to the leaderboard. */
    private JLabel savedLabel;

    /** Confirms quitting. */
    private JButton yesButton;

    /** Cancels quitting and goes back to the game. */
    private JButton noButton;

    /** Returns to the start screen after quitting. */
    private JButton menuButton;

    /** Closes the program after quitting. */
    private JButton exitButton;

    /**
     * Builds the quit screen and positions all of its components.
     */
    public QuitScreen() {
        titleLabel = new JLabel("", SwingConstants.CENTER);
        styleTitle(titleLabel);
        messageLabel = new JLabel("", SwingConstants.CENTER);
        messageLabel.setFont(new Font("Monospaced", Font.PLAIN, 16));

        statLabels = new JLabel[5];
        for (int i = 0; i < statLabels.length; i++) {
            statLabels[i] = new JLabel("");
            statLabels[i].setFont(new Font("Monospaced", Font.BOLD, 16));
        }
        savedLabel = new JLabel("", SwingConstants.CENTER);
        styleSubtitle(savedLabel);

        yesButton = new JButton("Yes, quit");
        noButton = new JButton("No, keep playing");
        menuButton = new JButton("Start Screen");
        exitButton = new JButton("Exit Game");
        styleButton(yesButton, new Color(196, 60, 120));
        styleButton(noButton, new Color(150, 150, 150));
        styleButton(menuButton, new Color(196, 60, 120));
        styleButton(exitButton, new Color(150, 150, 150));

        setBackground(new Color(255, 240, 246));
        setPreferredSize(new Dimension(600, 420));
        setLayout(null);
        add(titleLabel);
        add(messageLabel);
        for (JLabel l : statLabels) {
            add(l);
        }
        add(savedLabel);
        add(yesButton);
        add(noButton);
        add(menuButton);
        add(exitButton);

        titleLabel.setBounds(50, 40, 500, 45);
        messageLabel.setBounds(50, 150, 500, 30);
        for (int i = 0; i < statLabels.length; i++) {
            statLabels[i].setBounds(190, 110 + i * 32, 300, 26);
        }
        savedLabel.setBounds(50, 280, 500, 20);
        yesButton.setBounds(120, 230, 160, 40);
        noButton.setBounds(300, 230, 180, 40);
        menuButton.setBounds(120, 330, 160, 40);
        exitButton.setBounds(300, 330, 180, 40);

        showConfirm();
    }

    /**
     * Switches to the "Are you sure?" view.
     */
    public void showConfirm() {
        titleLabel.setText("QUIT GAME");
        messageLabel.setText("Are you sure you want to quit?");
        setConfirmVisible(true);
    }

    /**
     * Switches to the final stats view.
     *
     * @param name   the player's name
     * @param rank   the star rank
     * @param xp     the total XP
     * @param steps  the total steps
     * @param day    the day reached
     * @param saved  true if the result was saved on the leaderboard
     */
    public void showSummary(String name, int rank, int xp, int steps, int day, boolean saved) {
        titleLabel.setText("THANKS FOR PLAYING!");
        String[] stats = {"Player : " + name, "Rank   : " + rank + "-star", "XP     : " + xp,
                          "Steps  : " + steps, "Days   : " + day};
        for (int i = 0; i < statLabels.length; i++) {
            statLabels[i].setText(stats[i]);
        }
        savedLabel.setText(saved ? "Your result was added to the leaderboard."
                                 : "Could not save your result to the leaderboard.");
        setConfirmVisible(false);
    }

    /**
     * Shows either the confirm controls or the summary controls.
     *
     * @param confirm true for the confirm view, false for the summary view
     */
    private void setConfirmVisible(boolean confirm) {
        messageLabel.setVisible(confirm);
        yesButton.setVisible(confirm);
        noButton.setVisible(confirm);
        for (JLabel l : statLabels) {
            l.setVisible(!confirm);
        }
        savedLabel.setVisible(!confirm);
        menuButton.setVisible(!confirm);
        exitButton.setVisible(!confirm);
    }

    /**
     * Returns the "Yes, quit" button.
     *
     * @return the yes button
     */
    public JButton getYesButton() {
        return yesButton;
    }

    /**
     * Returns the "No, keep playing" button.
     *
     * @return the no button
     */
    public JButton getNoButton() {
        return noButton;
    }

    /**
     * Returns the Start Screen button.
     *
     * @return the start screen button
     */
    public JButton getMenuButton() {
        return menuButton;
    }

    /**
     * Returns the Exit Game button.
     *
     * @return the exit button
     */
    public JButton getExitButton() {
        return exitButton;
    }

    /**
     * Gives a label the screen's title style.
     *
     * @param label the label to style
     */
    private void styleTitle(JLabel label) {
        label.setFont(new Font("Monospaced", Font.BOLD, 28));
        label.setForeground(new Color(196, 60, 120));
    }

    /**
     * Gives a label the screen's subtitle style.
     *
     * @param label the label to style
     */
    private void styleSubtitle(JLabel label) {
        label.setFont(new Font("Monospaced", Font.ITALIC, 14));
        label.setForeground(new Color(110, 90, 130));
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
}
