import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.LineBorder;

/**
 * Candy Courier - CCPROG3 Machine Project (MCO2)
 *
 * SearchScreen is the View for Search Candies. The player picks a candy
 * type and flavor, and the screen lists the factories that produce it. It
 * only manages the GUI; the controller does the searching.
 */
public class SearchScreen extends JPanel {

    /** Screen title. */
    private JLabel titleLabel;

    /** Label beside the candy type drop-down. */
    private JLabel typeLabel;

    /** Label beside the flavor drop-down. */
    private JLabel flavorLabel;

    /** Drop-down of candy types. */
    private JComboBox<String> typeBox;

    /** Drop-down of flavors; the first choice is "Any flavor". */
    private JComboBox<String> flavorBox;

    /** Starts the search. */
    private JButton searchButton;

    /** Heading above the results, e.g. "Gummy (Ube) can be found in:". */
    private JLabel resultHeading;

    /** Holds the factories found by the search. */
    private DefaultListModel<String> resultModel;

    /** Shows the factories found by the search. */
    private JList<String> resultList;

    /** Goes back to the game screen. */
    private JButton backButton;

    /**
     * Builds the search screen and positions all of its components.
     *
     * @param types   the candy types to choose from
     * @param flavors the specific flavors to choose from
     */
    public SearchScreen(String[] types, String[] flavors) {
        titleLabel = new JLabel("SEARCH CANDIES", SwingConstants.CENTER);
        styleTitle(titleLabel);

        typeLabel = new JLabel("Candy type:");
        flavorLabel = new JLabel("Flavor:");
        typeLabel.setFont(new Font("Monospaced", Font.BOLD, 15));
        flavorLabel.setFont(new Font("Monospaced", Font.BOLD, 15));

        typeBox = new JComboBox<String>(types);
        String[] flavorChoices = new String[flavors.length + 1];
        flavorChoices[0] = "Any flavor";
        System.arraycopy(flavors, 0, flavorChoices, 1, flavors.length);
        flavorBox = new JComboBox<String>(flavorChoices);
        typeBox.setFont(new Font("Monospaced", Font.PLAIN, 14));
        flavorBox.setFont(new Font("Monospaced", Font.PLAIN, 14));

        searchButton = new JButton("Search");
        styleButton(searchButton, new Color(196, 60, 120));

        resultHeading = new JLabel(" ");
        resultHeading.setFont(new Font("Monospaced", Font.BOLD, 14));
        resultHeading.setForeground(new Color(110, 90, 130));

        resultModel = new DefaultListModel<String>();
        resultList = new JList<String>(resultModel);
        resultList.setFont(new Font("Monospaced", Font.PLAIN, 14));
        resultList.setFocusable(false);
        resultList.setSelectionModel(new DefaultListSelectionModel() {
            @Override
            public void setSelectionInterval(int a, int b) {
            }
        });
        JScrollPane scroll = new JScrollPane(resultList);
        scroll.setBorder(new LineBorder(new Color(196, 60, 120)));

        backButton = new JButton("Back");
        styleButton(backButton, new Color(150, 150, 150));

        setBackground(new Color(255, 240, 246));
        setPreferredSize(new Dimension(600, 420));
        setLayout(null);
        add(titleLabel);
        add(typeLabel);
        add(typeBox);
        add(flavorLabel);
        add(flavorBox);
        add(searchButton);
        add(resultHeading);
        add(scroll);
        add(backButton);

        titleLabel.setBounds(50, 15, 500, 45);
        typeLabel.setBounds(70, 80, 120, 28);
        typeBox.setBounds(190, 80, 180, 28);
        flavorLabel.setBounds(70, 118, 120, 28);
        flavorBox.setBounds(190, 118, 180, 28);
        searchButton.setBounds(400, 80, 130, 66);
        resultHeading.setBounds(70, 162, 460, 22);
        scroll.setBounds(70, 188, 460, 160);
        backButton.setBounds(225, 365, 150, 35);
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
     * Returns the Back button.
     *
     * @return the back button
     */
    public JButton getBackButton() {
        return backButton;
    }

    /**
     * Returns the candy type drop-down.
     *
     * @return the type drop-down
     */
    public JComboBox<String> getTypeBox() {
        return typeBox;
    }

    /**
     * Returns the flavor drop-down.
     *
     * @return the flavor drop-down
     */
    public JComboBox<String> getFlavorBox() {
        return flavorBox;
    }

    /**
     * Returns the chosen candy type.
     *
     * @return the candy type
     */
    public String getSelectedType() {
        return (String) typeBox.getSelectedItem();
    }

    /**
     * Returns the position of the chosen flavor (0 means "Any flavor").
     *
     * @return the flavor index
     */
    public int getSelectedFlavorIndex() {
        return flavorBox.getSelectedIndex();
    }

    /**
     * Enables or disables the flavor drop-down (candies without a flavor
     * have nothing to choose).
     *
     * @param enabled true if the candy type has flavors
     */
    public void setFlavorEnabled(boolean enabled) {
        flavorBox.setEnabled(enabled);
        flavorLabel.setEnabled(enabled);
        if (!enabled) {
            flavorBox.setSelectedIndex(0);
        }
    }

    /**
     * Shows the result of a search.
     *
     * @param heading the line above the list
     * @param lines   one line per factory found (empty if none)
     */
    public void setResults(String heading, ArrayList<String> lines) {
        resultHeading.setText(heading);
        resultModel.clear();
        for (String line : lines) {
            resultModel.addElement("  " + line);
        }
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
