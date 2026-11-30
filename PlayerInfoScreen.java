import java.awt.*;
import javax.swing.*;

/**
 * Candy Courier - CCPROG3 Machine Project (MCO2)
 *
 * PlayerInfoScreen is the View that shows the player's stats: name, rank,
 * XP, steps, current day, and what the current rank has unlocked. It only
 * displays what it is given.
 */
public class PlayerInfoScreen extends JPanel {

    /** Screen title. */
    private JLabel titleLabel;

    /** Shows the player's name. */
    private JLabel nameValue;

    /** Shows the player's rank. */
    private JLabel rankValue;

    /** Shows the player's total XP. */
    private JLabel xpValue;

    /** Shows the XP needed to reach the next rank. */
    private JLabel xpNextValue;

    /** Shows the number of steps taken. */
    private JLabel stepsValue;

    /** Shows the current day. */
    private JLabel dayValue;

    /** Shows the current size of the world. */
    private JLabel worldValue;

    /** Shows the current size of the factory grids. */
    private JLabel gridValue;

    /** Shows the inventory capacity. */
    private JLabel capacityValue;

    /** Shows whether diagonal movement is unlocked. */
    private JLabel diagonalValue;

    /** Bar showing progress toward the next star rank. */
    private JProgressBar xpBar;

    /** Goes back to the game screen. */
    private JButton backButton;

    /**
     * Builds the player info screen and positions all of its components.
     */
    public PlayerInfoScreen() {
        setBackground(new Color(255, 240, 246));
        setPreferredSize(new Dimension(600, 420));
        setLayout(null);

        titleLabel = new JLabel("PLAYER INFO", SwingConstants.CENTER);
        styleTitle(titleLabel);
        add(titleLabel);
        titleLabel.setBounds(50, 15, 500, 45);

        nameValue = addRow("Player name", 70);
        rankValue = addRow("Star rank", 94);
        xpValue = addRow("Total XP", 118);
        xpNextValue = addRow("XP to next rank", 142);
        stepsValue = addRow("Total steps", 166);
        dayValue = addRow("Day number", 190);

        xpBar = new JProgressBar(0, 100);
        xpBar.setStringPainted(true);
        xpBar.setFont(new Font("Monospaced", Font.BOLD, 12));
        xpBar.setForeground(new Color(196, 60, 120));
        xpBar.setBackground(Color.WHITE);
        add(xpBar);
        xpBar.setBounds(100, 222, 400, 20);

        JLabel perks = new JLabel("Unlocked by your rank");
        perks.setFont(new Font("Monospaced", Font.BOLD, 14));
        perks.setForeground(new Color(196, 60, 120));
        add(perks);
        perks.setBounds(100, 255, 400, 22);

        worldValue = addRow("World size", 280);
        gridValue = addRow("Production grid", 304);
        capacityValue = addRow("Inventory slots", 328);
        diagonalValue = addRow("Diagonal moves", 352);

        backButton = new JButton("Back");
        styleButton(backButton, new Color(150, 150, 150));
        add(backButton);
        backButton.setBounds(225, 380, 150, 32);
    }

    /**
     * Adds a "label : value" row and returns the value label.
     *
     * @param label the row's label text
     * @param y     the vertical position of the row
     * @return the label that shows the value
     */
    private JLabel addRow(String label, int y) {
        JLabel name = new JLabel(label);
        name.setFont(new Font("Monospaced", Font.BOLD, 15));
        JLabel value = new JLabel();
        value.setFont(new Font("Monospaced", Font.PLAIN, 15));
        value.setForeground(new Color(110, 90, 130));
        add(name);
        add(value);
        name.setBounds(100, y, 190, 22);
        value.setBounds(300, y, 220, 22);
        return value;
    }

    /**
     * Shows the player's stats.
     *
     * @param name      the player's name
     * @param rank      the star rank (0 to 5)
     * @param xp        the total XP
     * @param xpToNext  the XP needed for the next rank, or -1 if at max rank
     * @param steps     the total steps traveled
     * @param day       the current day number
     * @param barPct    progress to the next rank, 0 to 100
     */
    public void setInfo(String name, int rank, int xp, int xpToNext, int steps, int day, int barPct) {
        nameValue.setText(name);
        rankValue.setText(rank + "-star");
        xpValue.setText(String.valueOf(xp));
        xpNextValue.setText(xpToNext < 0 ? "- (max rank reached)" : String.valueOf(xpToNext));
        stepsValue.setText(String.valueOf(steps));
        dayValue.setText(String.valueOf(day));
        xpBar.setValue(barPct);
        xpBar.setString(xpToNext < 0 ? "MAX RANK" : barPct + "% to " + (rank + 1) + "-star");
    }

    /**
     * Shows what the player's current rank has unlocked.
     *
     * @param worldSize  the width/height of the world
     * @param gridSize   the width/height of a factory production grid
     * @param capacity   the number of inventory slots
     * @param diagonal   whether diagonal movement is unlocked
     */
    public void setPerks(int worldSize, int gridSize, int capacity, boolean diagonal) {
        worldValue.setText(worldSize + "x" + worldSize);
        gridValue.setText(gridSize + "x" + gridSize);
        capacityValue.setText(String.valueOf(capacity));
        diagonalValue.setText(diagonal ? "Unlocked" : "Locked (3-star)");
    }

    /**
     * Returns the Back button.
     *
     * @return the back button
     */
    public JButton getBackButton() {
        return backButton;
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
