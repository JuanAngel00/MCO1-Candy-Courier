import java.awt.*;
import javax.swing.*;
import javax.swing.border.LineBorder;

/**
 * Candy Courier - CCPROG3 Machine Project (MCO2)
 *
 * GameScreen is the View for the main game. It shows the world map, the
 * player's status, buttons to move, and buttons to open the other screens.
 * It only displays what it is given; the GameController decides what
 * happens when a button is clicked.
 */
public class GameScreen extends JPanel {

    /** Shows the day number. */
    private JLabel dayLabel;

    /** Shows the player's name, rank and XP. */
    private JLabel statusLabel;

    /** Shows the player's position. */
    private JLabel positionLabel;

    /** Holds one cell per tile of the world. */
    private JPanel mapPanel;

    /** Explains the symbols on the map. */
    private JLabel legendLabel;

    /** Movement buttons, arranged like a keypad (row, column). */
    private JButton[][] moveButtons;

    /** Opens the inventory screen. */
    private JButton inventoryButton;

    /** Opens the orders screen. */
    private JButton ordersButton;

    /** Opens the search screen. */
    private JButton searchButton;

    /** Opens the player info screen. */
    private JButton playerInfoButton;

    /** Opens the quit screen. */
    private JButton quitButton;

    /** Shows messages to the player. */
    private JLabel feedbackLabel;

    /**
     * Builds the game screen and positions all of its components.
     */
    public GameScreen() {
        dayLabel = new JLabel("DAY 1");
        dayLabel.setFont(new Font("Monospaced", Font.BOLD, 22));
        dayLabel.setForeground(new Color(196, 60, 120));

        statusLabel = new JLabel(" ");
        statusLabel.setFont(new Font("Monospaced", Font.BOLD, 13));
        positionLabel = new JLabel(" ");
        positionLabel.setFont(new Font("Monospaced", Font.PLAIN, 13));
        positionLabel.setForeground(new Color(110, 90, 130));

        mapPanel = new JPanel();
        mapPanel.setBorder(new LineBorder(new Color(196, 60, 120)));

        legendLabel = new JLabel("<html>ME you &nbsp; HM home &nbsp; F# factory<br>"
                + "letter house &nbsp; * delivered</html>");
        legendLabel.setFont(new Font("Monospaced", Font.PLAIN, 11));
        legendLabel.setForeground(new Color(110, 90, 130));

        String[][] arrows = {{"\u2196", "\u2191", "\u2197"}, {"\u2190", "", "\u2192"},
                {"\u2199", "\u2193", "\u2198"}};
        moveButtons = new JButton[3][3];
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (r == 1 && c == 1) {
                    continue;
                }
                moveButtons[r][c] = new JButton(arrows[r][c]);
                styleButton(moveButtons[r][c], new Color(196, 60, 120));
                moveButtons[r][c].setFont(new Font("SansSerif", Font.BOLD, 18));
                moveButtons[r][c].setActionCommand((r - 1) + "," + (c - 1));
            }
        }

        inventoryButton = new JButton("Inventory");
        ordersButton = new JButton("Orders");
        searchButton = new JButton("Search");
        playerInfoButton = new JButton("Player Info");
        quitButton = new JButton("Quit");
        styleButton(inventoryButton, new Color(140, 110, 200));
        styleButton(ordersButton, new Color(140, 110, 200));
        styleButton(searchButton, new Color(140, 110, 200));
        styleButton(playerInfoButton, new Color(140, 110, 200));
        styleButton(quitButton, new Color(150, 150, 150));

        feedbackLabel = new JLabel(" ", SwingConstants.CENTER);
        feedbackLabel.setFont(new Font("Monospaced", Font.PLAIN, 12));
        feedbackLabel.setForeground(new Color(200, 40, 40));

        setBackground(new Color(255, 240, 246));
        setPreferredSize(new Dimension(600, 420));
        setLayout(null);
        add(dayLabel);
        add(statusLabel);
        add(positionLabel);
        add(mapPanel);
        add(legendLabel);
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (moveButtons[r][c] != null) {
                    add(moveButtons[r][c]);
                    moveButtons[r][c].setBounds(395 + c * 55, 60 + r * 45, 50, 40);
                }
            }
        }
        add(inventoryButton);
        add(ordersButton);
        add(searchButton);
        add(playerInfoButton);
        add(quitButton);
        add(feedbackLabel);

        dayLabel.setBounds(20, 8, 150, 30);
        statusLabel.setBounds(170, 8, 420, 18);
        positionLabel.setBounds(170, 26, 420, 18);
        mapPanel.setBounds(20, 50, 330, 330);
        legendLabel.setBounds(365, 342, 230, 36);
        inventoryButton.setBounds(370, 210, 105, 32);
        ordersButton.setBounds(480, 210, 105, 32);
        searchButton.setBounds(370, 247, 105, 32);
        playerInfoButton.setBounds(480, 247, 105, 32);
        quitButton.setBounds(425, 288, 105, 32);
        feedbackLabel.setBounds(15, 385, 570, 24);
    }

    /**
     * Shows the world map. Each cell holds the text to show on that tile:
     * "ME" (player), "HM" (home), "F" followed by a number (factory), a house
     * letter (with "*" if delivered), or "" for an empty tile.
     *
     * @param cells the text of every tile, by row then column
     */
    public void setMap(String[][] cells) {
        int size = cells.length;
        mapPanel.removeAll();
        mapPanel.setLayout(new GridLayout(size, size));
        int fontSize = size <= 9 ? 14 : 10;
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                String text = cells[r][c];
                JLabel cell = new JLabel(text, SwingConstants.CENTER);
                cell.setOpaque(true);
                cell.setFont(new Font("Monospaced", Font.BOLD, fontSize));
                cell.setBorder(new LineBorder(new Color(235, 210, 225)));
                cell.setBackground(colorFor(text));
                if (text.equals("ME")) {
                    cell.setForeground(Color.WHITE);
                }
                mapPanel.add(cell);
            }
        }
        mapPanel.revalidate();
        mapPanel.repaint();
    }

    /**
     * Picks the background color of a map tile from its text.
     *
     * @param text the tile's text
     * @return the color of the tile
     */
    private Color colorFor(String text) {
        if (text.equals("ME")) {
            return new Color(196, 60, 120);
        } else if (text.equals("HM")) {
            return new Color(255, 214, 140);
        } else if (text.startsWith("F")) {
            return new Color(200, 185, 240);
        } else if (text.endsWith("*")) {
            return new Color(200, 235, 205);
        } else if (!text.isEmpty()) {
            return new Color(170, 215, 245);
        }
        return Color.WHITE;
    }

    /**
     * Shows the day and the player's status.
     *
     * @param day      the day number
     * @param status   the player's name, rank and XP as text
     * @param position the player's position as text
     */
    public void setStatus(int day, String status, String position) {
        dayLabel.setText("DAY " + day);
        statusLabel.setText(status);
        positionLabel.setText(position);
    }

    /**
     * Turns the diagonal movement buttons on or off.
     *
     * @param enabled true if diagonal movement is unlocked
     */
    public void setDiagonalEnabled(boolean enabled) {
        moveButtons[0][0].setEnabled(enabled);
        moveButtons[0][2].setEnabled(enabled);
        moveButtons[2][0].setEnabled(enabled);
        moveButtons[2][2].setEnabled(enabled);
    }

    /**
     * Shows a message to the player at the bottom of the screen.
     *
     * @param text the message to show
     */
    public void setFeedback(String text) {
        feedbackLabel.setText(text);
    }

    /**
     * Asks the player a yes or no question in a pop-up.
     *
     * @param title    the pop-up's title
     * @param question the question to ask
     * @return true if the player answered yes
     */
    public boolean askYesNo(String title, String question) {
        int answer = JOptionPane.showConfirmDialog(this, question, title, JOptionPane.YES_NO_OPTION);
        return answer == JOptionPane.YES_OPTION;
    }

    /**
     * Shows a message to the player in a pop-up.
     *
     * @param title   the pop-up's title
     * @param message the message to show
     */
    public void showMessage(String title, String message) {
        JOptionPane.showMessageDialog(this, message, title, JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Returns a movement button.
     *
     * @param r the button's row in the keypad (0 to 2)
     * @param c the button's column in the keypad (0 to 2)
     * @return the button, or null for the middle of the keypad
     */
    public JButton getMoveButton(int r, int c) {
        return moveButtons[r][c];
    }

    /**
     * Returns the Inventory button.
     *
     * @return the inventory button
     */
    public JButton getInventoryButton() {
        return inventoryButton;
    }

    /**
     * Returns the Orders button.
     *
     * @return the orders button
     */
    public JButton getOrdersButton() {
        return ordersButton;
    }

    /**
     * Returns the Search button.
     *
     * @return the search button
     */
    public JButton getSearchButton() {
        return searchButton;
    }

    /**
     * Returns the Player Info button.
     *
     * @return the player info button
     */
    public JButton getPlayerInfoButton() {
        return playerInfoButton;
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
     * Gives a button the screen's flat, colored style.
     *
     * @param button the button to style
     * @param color  the background color of the button
     */
    private void styleButton(JButton button, Color color) {
        button.setFont(new Font("Monospaced", Font.BOLD, 13));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setMargin(new Insets(0, 0, 0, 0));
    }
}