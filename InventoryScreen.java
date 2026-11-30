import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.LineBorder;

/**
 * Candy Courier - CCPROG3 Machine Project (MCO2)
 *
 * InventoryScreen is the View for the player's inventory. It lists every
 * candy the player is carrying and lets the player select one or more of
 * them to discard. It only manages the GUI; the controller does the
 * discarding.
 */
public class InventoryScreen extends JPanel {

    /** Screen title. */
    private JLabel titleLabel;

    /** Shows how many slots are used, e.g. "3 of 10 slots used". */
    private JLabel summaryLabel;

    /** Holds the candies shown in the inventory list. */
    private DefaultListModel<String> candyModel;

    /** Shows the candies being carried; several can be selected at once. */
    private JList<String> candyList;

    /** Short instructions above the list. */
    private JLabel hintLabel;

    /** Discards the selected candies. */
    private JButton discardButton;

    /** Goes back to the game screen. */
    private JButton backButton;

    /** Shows messages to the player. */
    private JLabel feedbackLabel;

    /**
     * Builds the inventory screen and positions all of its components.
     */
    public InventoryScreen() {
        titleLabel = new JLabel("INVENTORY", SwingConstants.CENTER);
        styleTitle(titleLabel);

        summaryLabel = new JLabel("", SwingConstants.CENTER);
        summaryLabel.setFont(new Font("Monospaced", Font.BOLD, 13));
        summaryLabel.setForeground(new Color(110, 90, 130));

        hintLabel = new JLabel("Hold Cmd/Ctrl or Shift to select several candies.");
        hintLabel.setFont(new Font("Monospaced", Font.ITALIC, 12));
        hintLabel.setForeground(new Color(110, 90, 130));

        candyModel = new DefaultListModel<String>();
        candyList = new JList<String>(candyModel);
        candyList.setFont(new Font("Monospaced", Font.PLAIN, 14));
        candyList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        JScrollPane scroll = new JScrollPane(candyList);
        scroll.setBorder(new LineBorder(new Color(196, 60, 120)));

        discardButton = new JButton("Discard Selected");
        styleButton(discardButton, new Color(196, 60, 120));
        backButton = new JButton("Back");
        styleButton(backButton, new Color(150, 150, 150));

        feedbackLabel = new JLabel(" ", SwingConstants.CENTER);
        feedbackLabel.setFont(new Font("Monospaced", Font.PLAIN, 13));
        feedbackLabel.setForeground(new Color(200, 40, 40));

        setBackground(new Color(255, 240, 246));
        setPreferredSize(new Dimension(600, 420));
        setLayout(null);
        add(titleLabel);
        add(summaryLabel);
        add(hintLabel);
        add(scroll);
        add(discardButton);
        add(backButton);
        add(feedbackLabel);

        titleLabel.setBounds(50, 15, 500, 45);
        summaryLabel.setBounds(50, 60, 500, 20);
        hintLabel.setBounds(70, 84, 460, 18);
        scroll.setBounds(70, 106, 460, 200);
        feedbackLabel.setBounds(50, 312, 500, 20);
        discardButton.setBounds(130, 345, 180, 35);
        backButton.setBounds(330, 345, 140, 35);
    }

    /**
     * Shows the candies being carried.
     *
     * @param candies  one line of text per candy, in inventory order
     * @param capacity the total number of inventory slots
     */
    public void setCandies(ArrayList<String> candies, int capacity) {
        candyModel.clear();
        for (String c : candies) {
            candyModel.addElement(" " + c);
        }
        summaryLabel.setText(candies.size() + " of " + capacity + " slots used");
    }

    /**
     * Returns the positions of the selected candies.
     *
     * @return the selected indices, in increasing order
     */
    public int[] getSelectedIndices() {
        return candyList.getSelectedIndices();
    }

    /**
     * Shows a message to the player.
     *
     * @param text the message to show
     */
    public void setFeedback(String text) {
        feedbackLabel.setText(text);
    }

    /**
     * Returns the Discard Selected button.
     *
     * @return the discard button
     */
    public JButton getDiscardButton() {
        return discardButton;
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