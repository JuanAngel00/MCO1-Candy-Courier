/**
 * Candy Courier - CCPROG3 Machine Project (MCO1)
 *
 * The Player class represents the Candy Courier. It keeps track of the
 * player's XP, position, steps taken and inventory. The player's star rank
 * (and everything unlocked by it) is computed from the total XP.
 */
public class Player {

    /** The name of the player. */
    private String name;

    /** The total experience points earned. */
    private int xp;

    /** The current row of the player in the full 15x15 world. */
    private int row;

    /** The current column of the player in the full 15x15 world. */
    private int col;

    /** The total number of steps traveled. */
    private int steps;

    /** The candies carried by the player. */
    private Inventory inventory;

    /**
     * Creates a new 0-star player with an empty inventory.
     *
     * @param name the name of the player
     * @param row  the starting row in the full 15x15 world
     * @param col  the starting column in the full 15x15 world
     */
    public Player(String name, int row, int col) {
        this.name = name;
        this.row = row;
        this.col = col;
        this.xp = 0;
        this.steps = 0;
        this.inventory = new Inventory(getMaxCandies());
    }

    /**
     * Returns the name of the player.
     *
     * @return the player name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the total XP of the player.
     *
     * @return the total XP
     */
    public int getXP() {
        return xp;
    }

    /**
     * Returns the current row of the player in the full 15x15 world.
     *
     * @return the row
     */
    public int getRow() {
        return row;
    }

    /**
     * Returns the current column of the player in the full 15x15 world.
     *
     * @return the column
     */
    public int getCol() {
        return col;
    }

    /**
     * Returns the total number of steps traveled.
     *
     * @return the steps traveled
     */
    public int getSteps() {
        return steps;
    }

    /**
     * Returns the player's inventory.
     *
     * @return the inventory
     */
    public Inventory getInventory() {
        return inventory;
    }

    /**
     * Computes the star rank from the total XP.
     * 0-star: below 100, 1-star: 100+, 2-star: 500+, 3-star: 1400+, 4-star: 3000+, 5-star: 5500+.
     *
     * @return the star rank (0 to 5)
     */
    public int getRank() {
        if (xp >= 5500) {
            return 5;
        } else if (xp >= 3000) {
            return 4;
        } else if (xp >= 1400) {
            return 3;
        } else if (xp >= 500) {
            return 2;
        } else if (xp >= 100) {
            return 1;
        }
        return 0;
    }

    /**
     * Computes how much more XP is needed to reach the next rank.
     *
     * @return the XP needed, or 0 if the player is already 5-star
     */
    public int getXPToNextRank() {
        int[] thresholds = {100, 500, 1400, 3000, 5500};
        int rank = getRank();
        if (rank >= 5) {
            return 0;
        }
        return thresholds[rank] - xp;
    }

    /**
     * Returns the world size unlocked by the player's rank (7, 9, 11, 13 or 15).
     *
     * @return the width/height of the world grid
     */
    public int getWorldSize() {
        return 7 + 2 * Math.min(getRank(), 4);
    }

    /**
     * Returns the factory production grid size unlocked by the player's rank (6 to 10).
     *
     * @return the width/height of the production grid
     */
    public int getGridSize() {
        return 6 + Math.min(getRank(), 4);
    }

    /**
     * Returns the inventory capacity unlocked by the player's rank (20 to 100).
     *
     * @return the maximum number of candies the player can carry
     */
    public int getMaxCandies() {
        return 20 * (Math.min(getRank(), 4) + 1);
    }

    /**
     * Checks whether the player can move diagonally (unlocked at 3-star).
     *
     * @return true if diagonal movement is unlocked
     */
    public boolean canMoveDiagonally() {
        return getRank() >= 3;
    }

    /**
     * Moves the player by the given amount and counts one step.
     * The caller is responsible for checking the world's borders first.
     *
     * @param dRow the change in row (-1, 0 or 1)
     * @param dCol the change in column (-1, 0 or 1)
     */
    public void move(int dRow, int dCol) {
        row += dRow;
        col += dCol;
        steps++;
    }

    /**
     * Adds XP to the player and updates the inventory capacity in case of a rank up.
     *
     * @param amount the XP to add
     */
    public void addXP(int amount) {
        xp += amount;
        inventory.setCapacity(getMaxCandies());
    }

    /**
     * Picks up the candy at a slot of a factory's production grid.
     *
     * @param f the factory to pick up from
     * @param r the row of the slot
     * @param c the column of the slot
     * @return true if the candy was picked up, false if the inventory is full or the slot is vacant
     */
    public boolean pickUpFrom(Factory f, int r, int c) {
        if (inventory.isFull() || f.getCandyAt(r, c) == null) {
            return false;
        }
        return inventory.addCandy(f.takeCandy(r, c));
    }

    /**
     * Delivers candies to a house and earns its XP reward.
     *
     * @param h the house to deliver to
     * @return true if the delivery was successful, false if already delivered or not enough candy
     */
    public boolean deliverTo(House h) {
        if (h.isDelivered() || !h.canBeFilledBy(inventory)) {
            return false;
        }
        h.collectFrom(inventory);
        addXP(h.getXPReward());
        return true;
    }

    /**
     * Displays the player's information.
     *
     * @param day the current day number
     */
    public void displayInfo(int day) {
        System.out.println("========== PLAYER INFO ==========");
        System.out.println("Player name       : " + name);
        System.out.println("Total XP          : " + xp);
        if (getRank() >= 5) {
            System.out.println("XP to next rank   : - (max rank reached)");
        } else {
            System.out.println("XP to next rank   : " + getXPToNextRank());
        }
        System.out.println("Star rank         : " + getRank() + "-star");
        System.out.println("Total steps       : " + steps);
        System.out.println("Day number        : " + day);
        System.out.println("=================================");
    }
}
