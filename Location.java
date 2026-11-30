/**
 * Candy Courier - CCPROG3 Machine Project (MCO2)
 *
 * The Location class is the parent of every building the player can visit
 * in the world. Each subclass decides how it is shown on the map.
 */
public abstract class Location {

    /** The name of the location, e.g. "Factory 1" or "House A". */
    private String name;

    /** The row of the location in the full 15x15 world. */
    private int row;

    /** The column of the location in the full 15x15 world. */
    private int col;

    /**
     * Creates a location with a name and a position.
     *
     * @param name the name of the location
     * @param row  the row in the full 15x15 world
     * @param col  the column in the full 15x15 world
     */
    public Location(String name, int row, int col) {
        this.name = name;
        this.row = row;
        this.col = col;
    }

    /**
     * Returns the name of the location.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the row of the location in the full 15x15 world.
     *
     * @return the row
     */
    public int getRow() {
        return row;
    }

    /**
     * Returns the column of the location in the full 15x15 world.
     *
     * @return the column
     */
    public int getCol() {
        return col;
    }

    /**
     * Returns the short label of the location without its prefix,
     * e.g. "1" for "Factory 1" or "A" for "House A".
     *
     * @return the label
     */
    protected String getLabel() {
        return name.substring(name.lastIndexOf(' ') + 1);
    }

    /**
     * Returns the text shown on this location's tile on the map.
     *
     * @return the tile text
     */
    public abstract String getTileText();
}
