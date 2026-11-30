import java.awt.*;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.border.LineBorder;

/**
 * Candy Courier - CCPROG3 Machine Project (MCO2)
 *
 * FactoryScreen is the View for the inside of a factory. It shows the
 * factory's production grid as buttons; clicking a candy picks it up. It
 * only displays what it is given; the FactoryController does the picking up.
 */
public class FactoryScreen extends JPanel {

    /** Shows the factory's name. */
    private JLabel titleLabel;

    /** Shows how full the inventory is. */
    private JLabel inventoryLabel;

    /** Holds one button per slot of the production grid. */
    private JPanel gridPanel;

    /** The slot buttons of the current grid. */
    private JButton[][] slotButtons;

    /** Short instructions beside the grid. */
    private JLabel hintLabel;

    /** Goes back to the game screen. */
    private JButton backButton;

    /** Shows messages to the player. */
    private JLabel feedbackLabel;

    /**
     * Builds the factory screen and positions all of its components.
     */
    public FactoryScreen() {
        titleLabel = new JLabel("", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Monospaced", Font.BOLD, 22));
        titleLabel.setForeground(new Color(196, 60, 120));

        inventoryLabel = new JLabel(" ", SwingConstants.CENTER);
        inventoryLabel.setFont(new Font("Monospaced", Font.BOLD, 13));
        inventoryLabel.setForeground(new Color(110, 90, 130));

        gridPanel = new JPanel();
        gridPanel.setBorder(new LineBorder(new Color(196, 60, 120)));

        hintLabel = new JLabel("<html>Click a candy to pick it up.<br><br>"
                + "Hover over a slot to see its full name.<br><br>"
                + "Empty slots are restocked tomorrow.</html>");
        hintLabel.setFont(new Font("Monospaced", Font.PLAIN, 12));
        hintLabel.setForeground(new Color(110, 90, 130));

        backButton = new JButton("Leave Factory");
        backButton.setFont(new Font("Monospaced", Font.BOLD, 14));
        backButton.setBackground(new Color(150, 150, 150));
        backButton.setForeground(Color.WHITE);
        backButton.setFocusPainted(false);
        backButton.setOpaque(true);
        backButton.setBorderPainted(false);

        feedbackLabel = new JLabel(" ", SwingConstants.CENTER);
        feedbackLabel.setFont(new Font("Monospaced", Font.PLAIN, 12));
        feedbackLabel.setForeground(new Color(200, 40, 40));

        setBackground(new Color(255, 240, 246));
        setPreferredSize(new Dimension(600, 420));
        setLayout(null);
        add(titleLabel);
        add(inventoryLabel);
        add(gridPanel);
        add(hintLabel);
        add(backButton);
        add(feedbackLabel);

        titleLabel.setBounds(20, 8, 560, 30);
        inventoryLabel.setBounds(20, 36, 560, 18);
        gridPanel.setBounds(20, 60, 400, 320);
        hintLabel.setBounds(435, 70, 150, 160);
        backButton.setBounds(435, 330, 150, 40);
        feedbackLabel.setBounds(15, 385, 570, 24);
    }

    /**
     * Builds a new grid of slot buttons. Every button reports its slot as
     * "row,col" in its action command.
     *
     * @param size     the width and height of the grid
     * @param listener the listener that handles clicks on the slots
     */
    public void buildGrid(int size, ActionListener listener) {
        gridPanel.removeAll();
        gridPanel.setLayout(new GridLayout(size, size, 2, 2));
        slotButtons = new JButton[size][size];
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                JButton b = new JButton();
                b.setFont(new Font("Monospaced", Font.BOLD, size <= 7 ? 11 : 9));
                b.setMargin(new Insets(0, 0, 0, 0));
                b.setFocusPainted(false);
                b.setOpaque(true);
                b.setBorderPainted(false);
                b.setActionCommand(r + "," + c);
                b.addActionListener(listener);
                slotButtons[r][c] = b;
                gridPanel.add(b);
            }
        }
        gridPanel.revalidate();
        gridPanel.repaint();
    }

    /**
     * Shows what is in one slot.
     *
     * @param r        the row of the slot
     * @param c        the column of the slot
     * @param label    the short text shown on the button ("" if empty)
     * @param fullName the full candy name, shown when hovering ("" if empty)
     */
    public void setSlot(int r, int c, String label, String fullName) {
        JButton b = slotButtons[r][c];
        boolean empty = fullName.isEmpty();
        b.setText(empty ? "" : "<html><center>" + label + "</center></html>");
        b.setToolTipText(empty ? "Empty slot" : fullName);
        b.setEnabled(!empty);
        b.setBackground(empty ? new Color(235, 230, 235) : new Color(255, 214, 230));
    }

    /**
     * Shows the factory's name and the inventory's fullness.
     *
     * @param title     the factory's name
     * @param inventory the inventory's fullness as text
     */
    public void setHeader(String title, String inventory) {
        titleLabel.setText(title);
        inventoryLabel.setText(inventory);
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
     * Returns the Leave Factory button.
     *
     * @return the back button
     */
    public JButton getBackButton() {
        return backButton;
    }
}