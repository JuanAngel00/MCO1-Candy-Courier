import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

/**
 * Candy Courier - CCPROG3 Machine Project (MCO2)
 *
 * OrdersScreen is the View that lists the orders of every house in the
 * world. Each house is shown as a card with its location, XP reward,
 * status (pending or delivered) and ordered candies. It only displays what
 * it is given.
 */
public class OrdersScreen extends JPanel {

    /** Screen title. */
    private JLabel titleLabel;

    /** Shows how many orders are delivered, e.g. "2 of 5 delivered". */
    private JLabel summaryLabel;

    /** Holds one card per house. */
    private JPanel cardsPanel;

    /** Scroll pane around the cards. */
    private JScrollPane scrollPane;

    /** Goes back to the game screen. */
    private JButton backButton;

    /**
     * Builds the orders screen and positions all of its components.
     */
    public OrdersScreen() {
        titleLabel = new JLabel("ORDERS", SwingConstants.CENTER);
        summaryLabel = new JLabel("", SwingConstants.CENTER);
        cardsPanel = new JPanel();
        scrollPane = new JScrollPane(cardsPanel);
        backButton = new JButton("Back");

        setBackground(Theme.BACKGROUND);
        Theme.styleTitle(titleLabel);
        Theme.styleSubtitle(summaryLabel);
        summaryLabel.setFont(new Font("Monospaced", Font.BOLD, 13));

        cardsPanel.setLayout(new BoxLayout(cardsPanel, BoxLayout.Y_AXIS));
        cardsPanel.setBackground(Color.WHITE);
        cardsPanel.setBorder(new EmptyBorder(8, 8, 8, 8));
        scrollPane.setBorder(new LineBorder(Theme.PINK));
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        Theme.styleButton(backButton, Theme.GRAY);

        setPreferredSize(new Dimension(600, 420));
        setLayout(null);
        add(titleLabel);
        add(summaryLabel);
        add(scrollPane);
        add(backButton);

        titleLabel.setBounds(50, 15, 500, 45);
        summaryLabel.setBounds(50, 60, 500, 20);
        scrollPane.setBounds(50, 88, 500, 255);
        backButton.setBounds(225, 360, 150, 35);
    }

    /**
     * Shows the given orders. Each order is
     * {name (String), location (String), xp (Integer), delivered (Boolean),
     * items (ArrayList of String)}.
     *
     * @param orders the orders to show
     */
    public void setOrders(ArrayList<Object[]> orders) {
        cardsPanel.removeAll();
        int delivered = 0;
        for (Object[] o : orders) {
            boolean done = (Boolean) o[3];
            if (done) {
                delivered++;
            }
            cardsPanel.add(buildCard((String) o[0], (String) o[1], (Integer) o[2], done,
                    castItems(o[4])));
            cardsPanel.add(Box.createVerticalStrut(8));
        }
        if (orders.isEmpty()) {
            JLabel none = new JLabel("There are no orders yet.");
            none.setFont(new Font("Monospaced", Font.PLAIN, 14));
            cardsPanel.add(none);
        }
        summaryLabel.setText(delivered + " of " + orders.size() + " delivered");
        cardsPanel.revalidate();
        cardsPanel.repaint();
        scrollPane.getVerticalScrollBar().setValue(0);
    }

    /**
     * Converts the items entry of an order row to a list of text.
     *
     * @param o the items entry
     * @return the items as a list of text
     */
    @SuppressWarnings("unchecked")
    private ArrayList<String> castItems(Object o) {
        return (ArrayList<String>) o;
    }

    /**
     * Builds the card of one house.
     *
     * @param name      the house name
     * @param location  the house coordinates as text
     * @param xp        the XP reward
     * @param delivered whether the order is already delivered
     * @param items     the ordered candies as text
     * @return the card
     */
    private JPanel buildCard(String name, String location, int xp, boolean delivered,
                             ArrayList<String> items) {
        Color accent = delivered ? Theme.GREEN : Theme.PINK;

        JLabel header = new JLabel(name + "  " + location);
        header.setFont(new Font("Monospaced", Font.BOLD, 14));
        header.setForeground(Color.WHITE);
        JLabel status = new JLabel(xp + " XP  |  " + (delivered ? "DELIVERED" : "PENDING"));
        status.setFont(new Font("Monospaced", Font.BOLD, 12));
        status.setForeground(Color.WHITE);

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(accent);
        top.setBorder(new EmptyBorder(4, 8, 4, 8));
        top.add(header, BorderLayout.WEST);
        top.add(status, BorderLayout.EAST);

        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setBackground(delivered ? new Color(238, 246, 240) : Color.WHITE);
        body.setBorder(new EmptyBorder(4, 14, 6, 8));
        for (String item : items) {
            JLabel l = new JLabel("- " + item);
            l.setFont(new Font("Monospaced", Font.PLAIN, 13));
            l.setForeground(delivered ? Theme.MUTED : Color.BLACK);
            body.add(l);
        }

        JPanel card = new JPanel(new BorderLayout());
        card.setBorder(new LineBorder(accent));
        card.add(top, BorderLayout.NORTH);
        card.add(body, BorderLayout.CENTER);
        card.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, card.getPreferredSize().height));
        return card;
    }

    /**
     * Returns the Back button.
     *
     * @return the back button
     */
    public JButton getBackButton() {
        return backButton;
    }
}
