import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;

/**
 * Candy Courier - CCPROG3 Machine Project (MCO2)
 *
 * The Leaderboard is the Model for the leaderboard. It loads the entries from
 * the leaderboard text file, keeps them sorted, adds new results, and saves
 * them back to the file.
 */
public class Leaderboard {

    /** The path of the leaderboard text file. */
    private String filePath;

    /** The entries on the leaderboard, kept in leaderboard order. */
    private ArrayList<LeaderboardEntry> entries;

    /**
     * Creates a leaderboard that reads from and saves to the given file.
     * Call load() to read the file.
     *
     * @param filePath the path of the leaderboard text file
     */
    public Leaderboard(String filePath) {
        this.filePath = filePath;
        this.entries = new ArrayList<LeaderboardEntry>();
    }

    /**
     * Reads all entries from the leaderboard file and sorts them. Blank lines
     * and lines in the wrong format are skipped. If the file does not exist
     * yet, the leaderboard is simply empty.
     *
     * @return true if the file was read, false if it could not be read
     */
    public boolean load() {
        entries.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    LeaderboardEntry entry = LeaderboardEntry.fromLine(line);
                    if (entry != null) {
                        entries.add(entry);
                    }
                }
            }
        } catch (IOException e) {
            return false;
        }
        sort();
        return true;
    }

    /**
     * Writes all entries to the leaderboard file, one per line, in
     * leaderboard order.
     *
     * @return true if the file was saved, false if it could not be written
     */
    public boolean save() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            for (LeaderboardEntry entry : entries) {
                writer.println(entry.toLine());
            }
        } catch (IOException e) {
            return false;
        }
        return true;
    }

    /**
     * Adds a player's result to the leaderboard and re-sorts it. This does
     * not save the file; call save() afterwards.
     *
     * @param entry the result to add
     */
    public void addEntry(LeaderboardEntry entry) {
        entries.add(entry);
        sort();
    }

    /**
     * Records a player's result: loads the latest file, adds the result,
     * and saves the file.
     *
     * @param name  the player's name
     * @param stars the player's star rank
     * @param days  the number of days spent
     * @param steps the total number of steps taken
     * @return true if the result was saved, false if the file could not be written
     */
    public boolean record(String name, int stars, int days, int steps) {
        load();
        addEntry(new LeaderboardEntry(name, stars, days, steps));
        return save();
    }

    /**
     * Sorts the entries by star rank, then days spent, then total steps.
     */
    private void sort() {
        Collections.sort(entries);
    }

    /**
     * Returns a copy of the entries in leaderboard order.
     *
     * @return the entries
     */
    public ArrayList<LeaderboardEntry> getEntries() {
        return new ArrayList<LeaderboardEntry>(entries);
    }

    /**
     * Returns the position of the entry at the given index, starting at 1.
     * Tied entries (same stars, days, and steps) share the same position.
     *
     * @param index the index of the entry in getEntries()
     * @return the entry's position on the leaderboard
     */
    public int getPosition(int index) {
        int position = index + 1;
        while (index > 0 && entries.get(index).compareTo(entries.get(index - 1)) == 0) {
            index--;
            position = index + 1;
        }
        return position;
    }
}
