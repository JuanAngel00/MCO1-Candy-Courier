import java.util.ArrayList;
import java.util.Random;

/**
 * Candy Courier - CCPROG3 Machine Project (MCO1)
 *
 * The Factory class represents a candy factory in the world.
 * Each factory produces only certain kinds of candy and has a candy
 * production grid that is filled with randomly generated candies.
 * The grid grows with the player's rank; new slots stay empty until
 * the next refresh (the next day).
 */
public class Factory {

    /** The name of the factory, e.g. "Factory 1" or "Factory X". */
    private String name;

    /** The row of the factory in the full 15x15 world. */
    private int row;

    /** The column of the factory in the full 15x15 world. */
    private int col;

    /** One sample candy for each kind of candy this factory can produce. */
    private ArrayList<Candy> products;

    /** The candy production grid; a null slot is a vacant slot. */
    private Candy[][] grid;

    /** The current usable size of the production grid (gridSize x gridSize). */
    private int gridSize;

    /** The largest possible size of the production grid. */
    private int maxGridSize = 10;

    /** Random number generator used to generate candies. */
    private Random rand;

    /**
     * Creates a factory with no products yet and an empty production grid.
     *
     * @param name     the name of the factory
     * @param row      the row in the full 15x15 world
     * @param col      the column in the full 15x15 world
     * @param gridSize the starting size of the production grid
     */
    public Factory(String name, int row, int col, int gridSize) {
        this.name = name;
        this.row = row;
        this.col = col;
        this.gridSize = gridSize;
        this.products = new ArrayList<Candy>();
        this.grid = new Candy[maxGridSize][maxGridSize];
        this.rand = new Random();
    }

    /**
     * Returns the name of the factory.
     *
     * @return the factory name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the row of the factory in the full 15x15 world.
     *
     * @return the row
     */
    public int getRow() {
        return row;
    }

    /**
     * Returns the column of the factory in the full 15x15 world.
     *
     * @return the column
     */
    public int getCol() {
        return col;
    }

    /**
     * Returns the current size of the production grid.
     *
     * @return the grid size
     */
    public int getGridSize() {
        return gridSize;
    }

    /**
     * Adds a kind of candy that this factory can produce.
     *
     * @param type   the candy type
     * @param flavor the flavor, or "" if the candy has no flavor
     */
    public void addProduct(String type, String flavor) {
        if (flavor.isEmpty()) {
            products.add(new Candy(type));
        } else {
            products.add(new Candy(type, flavor));
        }
    }

    /**
     * Checks whether this factory can produce a given candy.
     *
     * @param type   the candy type
     * @param flavor the flavor; "Any" accepts any flavor of the type
     * @return true if the factory produces that candy
     */
    public boolean produces(String type, String flavor) {
        for (Candy p : products) {
            if (p.getType().equals(type) && (flavor.equals("Any") || p.getFlavor().equals(flavor))) {
                return true;
            }
        }
        return false;
    }

    /**
     * Refreshes the factory: every usable slot (including vacant ones)
     * is replaced with a newly generated random candy.
     */
    public void refresh() {
        for (int r = 0; r < gridSize; r++) {
            for (int c = 0; c < gridSize; c++) {
                grid[r][c] = generateRandomCandy();
            }
        }
    }

    /**
     * Expands the production grid. The new row at the bottom and new
     * column on the right stay vacant until the next refresh.
     *
     * @param newSize the new size of the grid
     */
    public void expandGrid(int newSize) {
        if (newSize > gridSize && newSize <= maxGridSize) {
            gridSize = newSize;
        }
    }

    /**
     * Returns the candy at the given slot without removing it.
     *
     * @param r the row of the slot
     * @param c the column of the slot
     * @return the candy, or null if the slot is vacant or outside the grid
     */
    public Candy getCandyAt(int r, int c) {
        if (r < 0 || c < 0 || r >= gridSize || c >= gridSize) {
            return null;
        }
        return grid[r][c];
    }

    /**
     * Takes the candy from the given slot, leaving the slot vacant.
     *
     * @param r the row of the slot
     * @param c the column of the slot
     * @return the candy taken, or null if the slot is vacant or outside the grid
     */
    public Candy takeCandy(int r, int c) {
        Candy taken = getCandyAt(r, c);
        if (taken != null) {
            grid[r][c] = null;
        }
        return taken;
    }

    /**
     * Displays the production grid with row and column numbers.
     * Vacant slots are shown as "------".
     */
    public void displayGrid() {
        System.out.print("     ");
        for (int c = 0; c < gridSize; c++) {
            System.out.printf("%-8d", c);
        }
        System.out.println();
        for (int r = 0; r < gridSize; r++) {
            System.out.printf("%-5d", r);
            for (int c = 0; c < gridSize; c++) {
                String cell = (grid[r][c] == null) ? "------" : grid[r][c].getCode();
                System.out.printf("%-8s", cell);
            }
            System.out.println();
        }
    }

    /**
     * Displays the list of candies this factory produces, with their grid codes.
     */
    public void displayProducts() {
        System.out.println(name + " produces:");
        for (Candy p : products) {
            System.out.printf("  %-7s = %s%n", p.getCode(), p);
        }
    }

    /**
     * Generates a random candy from the list of products of this factory.
     *
     * @return a new randomly chosen candy, or null if the factory has no products
     */
    private Candy generateRandomCandy() {
        if (products.isEmpty()) {
            return null;
        }
        Candy sample = products.get(rand.nextInt(products.size()));
        if (sample.hasFlavor()) {
            return new Candy(sample.getType(), sample.getFlavor());
        }
        return new Candy(sample.getType());
    }
}
