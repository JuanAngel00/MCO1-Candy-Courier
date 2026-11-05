import java.util.ArrayList;

/**
 * Candy Courier - CCPROG3 Machine Project (MCO1)
 *
 * The House class represents a house in the world that has placed a candy order.
 * The order is made up of one or more OrderItems. Once the order is delivered,
 * the house no longer triggers any event.
 */
public class House {

    /** The name of the house, e.g. "House A". */
    private String name;

    /** The row of the house in the full 15x15 world. */
    private int row;

    /** The column of the house in the full 15x15 world. */
    private int col;

    /** The items in this house's order. */
    private ArrayList<OrderItem> items;

    /** The XP the player earns after delivering this order. */
    private int xpReward;

    /** Whether the order of this house has already been delivered. */
    private boolean isDelivered;

    /**
     * Creates a house with an empty order.
     *
     * @param name     the name of the house
     * @param row      the row in the full 15x15 world
     * @param col      the column in the full 15x15 world
     * @param xpReward the XP earned after delivering the order
     */
    public House(String name, int row, int col, int xpReward) {
        this.name = name;
        this.row = row;
        this.col = col;
        this.xpReward = xpReward;
        this.items = new ArrayList<OrderItem>();
        this.isDelivered = false;
    }

    /**
     * Returns the name of the house.
     *
     * @return the house name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the row of the house in the full 15x15 world.
     *
     * @return the row
     */
    public int getRow() {
        return row;
    }

    /**
     * Returns the column of the house in the full 15x15 world.
     *
     * @return the column
     */
    public int getCol() {
        return col;
    }

    /**
     * Returns the XP earned after delivering the order.
     *
     * @return the XP reward
     */
    public int getXPReward() {
        return xpReward;
    }

    /**
     * Checks whether the order has already been delivered.
     *
     * @return true if delivered
     */
    public boolean isDelivered() {
        return isDelivered;
    }

    /**
     * Adds an item to this house's order.
     *
     * @param type   the candy type
     * @param flavor the flavor ("Any" for any flavor, "" if the candy has no flavor)
     * @param qty    the quantity ordered
     */
    public void addItem(String type, String flavor, int qty) {
        items.add(new OrderItem(type, flavor, qty));
    }

    /**
     * Checks whether an inventory has enough candies to complete this order.
     * Specific flavors are reserved first, so a candy is never counted twice
     * (e.g. "20x Pastillas (any flavor)" + "10x Pastillas (Durian)").
     *
     * @param inv the inventory to check
     * @return true if the order can be completed with the candies in the inventory
     */
    public boolean canBeFilledBy(Inventory inv) {
        for (OrderItem item : items) {
            if (!item.isAnyFlavor()) {
                if (inv.countMatching(item.getType(), item.getFlavor()) < item.getQuantity()) {
                    return false;
                }
            } else {
                int reserved = 0;
                for (OrderItem other : items) {
                    if (!other.isAnyFlavor() && other.getType().equals(item.getType())) {
                        reserved += other.getQuantity();
                    }
                }
                int available = inv.countMatching(item.getType(), "Any") - reserved;
                if (available < item.getQuantity()) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Takes the ordered candies out of the inventory and marks the order as delivered.
     * Items with a specific flavor are collected before "any flavor" items.
     * This should only be called after canBeFilledBy returns true.
     *
     * @param inv the inventory to take the candies from
     */
    public void collectFrom(Inventory inv) {
        for (int pass = 1; pass <= 2; pass++) {
            for (OrderItem item : items) {
                if ((pass == 1) == item.isAnyFlavor()) {
                    continue;
                }
                int needed = item.getQuantity();
                for (int i = inv.getCount() - 1; i >= 0 && needed > 0; i--) {
                    if (item.matches(inv.getCandy(i))) {
                        inv.removeCandy(i);
                        needed--;
                    }
                }
            }
        }
        isDelivered = true;
    }

    /**
     * Displays this house's order, its coordinates and its XP reward.
     *
     * @param offset the value subtracted from the 15x15 coordinates to get the
     *               coordinates in the currently visible world
     */
    public void displayOrder(int offset) {
        String status = isDelivered ? "DELIVERED" : "PENDING";
        System.out.println(name + " at (" + (row - offset) + ", " + (col - offset) + ")  |  XP: "
                + xpReward + "  |  " + status);
        for (OrderItem item : items) {
            System.out.println("    - " + item);
        }
    }
}
