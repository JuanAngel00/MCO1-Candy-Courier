/**
 * Candy Courier - CCPROG3 Machine Project (MCO2)
 *
 * A LeaderboardEntry is one player's result on the leaderboard: their name,
 * star rank, days spent, and total steps. Entries compare themselves so the
 * leaderboard can be sorted by star rank (more is better), then days spent
 * (fewer is better), then total steps (fewer is better).
 */
public class LeaderboardEntry implements Comparable<LeaderboardEntry> {

    /** The player's name. */
    private String name;

    /** The player's star rank (0 to 5). */
    private int stars;

    /** The number of days the player spent. */
    private int days;

    /** The total number of steps the player took. */
    private int steps;

    /**
     * Creates a leaderboard entry.
     *
     * @param name  the player's name
     * @param stars the player's star rank
     * @param days  the number of days spent
     * @param steps the total number of steps taken
     */
    public LeaderboardEntry(String name, int stars, int days, int steps) {
        this.name = name;
        this.stars = stars;
        this.days = days;
        this.steps = steps;
    }

    /**
     * Creates an entry from one line of the leaderboard file, for example
     * "Callie, 5-star, 99 days, 9999 steps".
     *
     * @param line one line from the leaderboard file
     * @return the entry, or null if the line is not in the expected format
     */
    public static LeaderboardEntry fromLine(String line) {
        String[] parts = line.trim().split(",\\s*");
        if (parts.length != 4) {
            return null;
        }
        try {
            String name = parts[0].trim();
            int stars = Integer.parseInt(parts[1].replace("-star", "").trim());
            int days = Integer.parseInt(parts[2].replace("days", "").trim());
            int steps = Integer.parseInt(parts[3].replace("steps", "").trim());
            return new LeaderboardEntry(name, stars, days, steps);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    /**
     * Returns this entry as one line in the leaderboard file's format.
     *
     * @return the line, for example "Callie, 5-star, 99 days, 9999 steps"
     */
    public String toLine() {
        return name + ", " + stars + "-star, " + days + " days, " + steps + " steps";
    }

    /**
     * Compares this entry with another for leaderboard order. An entry that
     * should appear higher on the leaderboard comes first.
     *
     * @param other the entry to compare with
     * @return a negative number if this entry ranks higher, a positive number
     *         if it ranks lower, or 0 if the two are tied
     */
    @Override
    public int compareTo(LeaderboardEntry other) {
        if (this.stars != other.stars) {
            return other.stars - this.stars;
        }
        if (this.days != other.days) {
            return this.days - other.days;
        }
        return this.steps - other.steps;
    }

    /**
     * Returns the player's name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the player's star rank.
     *
     * @return the star rank
     */
    public int getStars() {
        return stars;
    }

    /**
     * Returns the number of days the player spent.
     *
     * @return the days spent
     */
    public int getDays() {
        return days;
    }

    /**
     * Returns the total number of steps the player took.
     *
     * @return the total steps
     */
    public int getSteps() {
        return steps;
    }
}
