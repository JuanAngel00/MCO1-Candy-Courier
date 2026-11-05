import java.util.ArrayList;

/**
 * Candy Courier - CCPROG3 Machine Project (MCO1)
 *
 * The Inventory class holds the candies the player is carrying.
 * Each slot holds exactly one candy, so the capacity is the maximum
 * number of candies the player can carry.
 */
public class Inventory {

    /** The candies currently carried; one element = one slot. */
    private ArrayList<Candy> candies;

    /** The maximum number of candies that can be carried. */
    private int capacity;

    /**
     * Creates an empty inventory with the given capacity.
     *
     * @param capacity the maximum number of candies
     */
    public Inventory(int capacity) {
        this.candies = new ArrayList<Candy>();
        this.capacity = capacity;
    }

    /**
     * Returns the maximum number of candies that can be carried.
     *
     * @return the capacity
     */
    public int getCapacity() {
        return capacity;
    }

    /**
     * Sets a new capacity (used when the player ranks up).
     *
     * @param capacity the new capacity
     */
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    /**
     * Returns the number of candies currently carried.
     *
     * @return the number of used slots
     */
    public int getCount() {
        return candies.size();
    }

    /**
     * Returns the number of empty slots left.
     *
     * @return the number of free slots
     */
    public int getFreeSlots() {
        return capacity - candies.size();
    }

    /**
     * Checks whether the inventory is full.
     *
     * @return true if no free slots are left
     */
    public boolean isFull() {
        return candies.size() >= capacity;
    }

    /**
     * Returns the candy in the given slot.
     *
     * @param index the slot index (starting at 0)
     * @return the candy, or null if the index is invalid
     */
    public Candy getCandy(int index) {
        if (index < 0 || index >= candies.size()) {
            return null;
        }
        return candies.get(index);
    }

    /**
     * Adds a candy to the inventory if there is space.
     *
     * @param c the candy to add
     * @return true if it was added, false if the inventory is full or the candy is null
     */
    public boolean addCandy(Candy c) {
        if (c == null || isFull()) {
            return false;
        }
        candies.add(c);
        return true;
    }

    /**
     * Removes the candy in the given slot.
     *
     * @param index the slot index (starting at 0)
     * @return the removed candy, or null if the index is invalid
     */
    public Candy removeCandy(int index) {
        if (index < 0 || index >= candies.size()) {
            return null;
        }
        return candies.remove(index);
    }

    /**
     * Counts the candies of a given type and flavor.
     *
     * @param type   the candy type
     * @param flavor the flavor; "Any" counts every flavor of that type
     * @return the number of matching candies
     */
    public int countMatching(String type, String flavor) {
        int count = 0;
        for (Candy c : candies) {
            if (c.getType().equals(type) && (flavor.equals("Any") || c.getFlavor().equals(flavor))) {
                count++;
            }
        }
        return count;
    }

    /**
     * Removes up to qty candies of the given type and flavor (used when discarding).
     *
     * @param type   the candy type
     * @param flavor the flavor; "Any" matches every flavor of that type
     * @param qty    how many candies to remove
     * @return the number of candies actually removed
     */
    public int removeMatching(String type, String flavor, int qty) {
        int removed = 0;
        for (int i = candies.size() - 1; i >= 0 && removed < qty; i--) {
            Candy c = candies.get(i);
            if (c.getType().equals(type) && (flavor.equals("Any") || c.getFlavor().equals(flavor))) {
                candies.remove(i);
                removed++;
            }
        }
        return removed;
    }

    /**
     * Returns one sample of each different kind of candy carried,
     * in the order they were first picked up.
     *
     * @return a list of distinct candies
     */
    public ArrayList<Candy> getDistinctCandies() {
        ArrayList<Candy> distinct = new ArrayList<Candy>();
        for (Candy c : candies) {
            boolean found = false;
            for (Candy d : distinct) {
                if (d.isSameAs(c)) {
                    found = true;
                }
            }
            if (!found) {
                distinct.add(c);
            }
        }
        return distinct;
    }

    /**
     * Displays the inventory grouped by kind of candy, with a number for each group.
     */
    public void display() {
        System.out.println("Inventory (" + candies.size() + "/" + capacity + " slots used):");
        if (candies.isEmpty()) {
            System.out.println("  (empty)");
            return;
        }
        ArrayList<Candy> distinct = getDistinctCandies();
        for (int i = 0; i < distinct.size(); i++) {
            Candy d = distinct.get(i);
            System.out.println("  " + (i + 1) + ". " + d + " x" + countMatching(d.getType(), d.getFlavor()));
        }
    }
}
