import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

/**
 * Candy Courier - CCPROG3 Machine Project (MCO2)
 *
 * LeaderboardScreen is the View for the leaderboard. It shows the players in
 * a table, ranked by star rank, then days spent, then total steps. It only
 * displays what it is given and never reads the leaderboard file itself.
 */
public class LeaderboardScreen extends JPanel {

    /** Screen title. */
    private JLabel titleLabel;

    /** Short note on how the leaderboard is ranked. */
    private JLabel subtitleLabel;

    /** Table data: one row per player. */
    private DefaultTableModel tableModel;

    /** Table that shows the leaderboard. */
    private JTable table;

    /** Scroll pane around the table. */
    private JScrollPane scrollPane;

    /** Shown when the leaderboard has no players yet. */
    private JLabel emptyLabel;

    /** Goes back to the start screen. */
    private JButton backButton;

    /**
     * Builds the leaderboard screen and positions all of its components.
     */
    public LeaderboardScreen() {
        titleLabel = new JLabel("LEADERBOARD", SwingConstants.CENTER);
        subtitleLabel = new JLabel("Ranked by stars, then fewest days, then fewest steps",
                SwingConstants.CENTER);
        tableModel = new DefaultTableModel(new String[] {"#", "Name", "Rank", "Days", "Steps"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        scrollPane = new JScrollPane(table);
        emptyLabel = new JLabel("No players on the leaderboard yet.", SwingConstants.CENTER);
        backButton = new JButton("Back");

        setBackground(new Color(255, 240, 246));
        titleLabel.setFont(new Font("Monospaced", Font.BOLD, 36));
        titleLabel.setForeground(new Color(196, 60, 120));
        subtitleLabel.setFont(new Font("Monospaced", Font.ITALIC, 12));
        subtitleLabel.setForeground(new Color(110, 90, 130));

        table.setFont(new Font("Monospaced", Font.PLAIN, 15));
        table.setRowHeight(28);
        table.setFocusable(false);
        table.setRowSelectionAllowed(false);
        table.setShowVerticalLines(false);
        table.setGridColor(new Color(235, 210, 225));
        table.getTableHeader().setFont(new Font("Monospaced", Font.BOLD, 15));
        table.getTableHeader().setBackground(new Color(196, 60, 120));
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setReorderingAllowed(false);
        table.getTableHeader().setResizingAllowed(false);

        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) {
            if (i != 1) {
                table.getColumnModel().getColumn(i).setCellRenderer(center);
            }
        }
        int[] widths = {40, 200, 90, 80, 90};
        for (int i = 0; i < widths.length; i++) {
            table.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        }
        scrollPane.setColumnHeaderView(table.getTableHeader());
        scrollPane.getViewport().setBackground(Color.WHITE);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(196, 60, 120)));

        emptyLabel.setFont(new Font("Monospaced", Font.PLAIN, 14));
        emptyLabel.setForeground(new Color(110, 90, 130));
        emptyLabel.setVisible(false);

        backButton.setFont(new Font("Monospaced", Font.BOLD, 15));
        backButton.setBackground(new Color(150, 150, 150));
        backButton.setForeground(Color.WHITE);
        backButton.setFocusPainted(false);
        backButton.setOpaque(true);
        backButton.setBorderPainted(false);

        setPreferredSize(new Dimension(600, 420));
        setLayout(null);

        add(titleLabel);
        add(subtitleLabel);
        add(emptyLabel);
        add(scrollPane);
        add(backButton);

        titleLabel.setBounds(50, 25, 500, 45);
        subtitleLabel.setBounds(50, 70, 500, 20);
        scrollPane.setBounds(50, 105, 500, 230);
        emptyLabel.setBounds(50, 200, 500, 25);
        backButton.setBounds(225, 355, 150, 35);
    }

    /**
     * Shows the given players in the table. Each row is
     * {position, name, stars, days, steps}.
     *
     * @param rows the rows to show, already in leaderboard order
     */
    public void setRows(ArrayList<Object[]> rows) {
        tableModel.setRowCount(0);
        for (Object[] row : rows) {
            tableModel.addRow(row);
        }
        emptyLabel.setVisible(rows.isEmpty());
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
