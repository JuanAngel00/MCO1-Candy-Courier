import java.util.ArrayList;

/**
 * Candy Courier - CCPROG3 Machine Project (MCO1)
 *
 * The World class represents the map the player travels in. Internally every
 * building is stored at its position in the final 15x15 world; only the
 * centered size x size area is accessible. When the world expands, one ring
 * of tiles is added on every side, which reveals the buildings in that ring.
 */
public class World {

    /** The current accessible size of the world (7, 9, 11, 13 or 15). */
    private int size;

    /** The size of the fully expanded world. */
    private int maxSize = 15;

    /** The row of the player's home (center of the 15x15 world). */
    private int homeRow = 7;

    /** The column of the player's home (center of the 15x15 world). */
    private int homeCol = 7;

    /** All factories in the world. */
    private ArrayList<Factory> factories;

    /** All houses in the world. */
    private ArrayList<House> houses;

    /**
     * Creates the starting 7x7 world with all factories and houses from the specifications.
     */
    public World() {
        this.size = 7;
        this.factories = new ArrayList<Factory>();
        this.houses = new ArrayList<House>();
        setupFactories();
        setupHouses();
    }

    /**
     * Returns the current accessible size of the world.
     *
     * @return the world size
     */
    public int getSize() {
        return size;
    }

    /**
     * Returns the row of the player's home in the full 15x15 world.
     *
     * @return the home row
     */
    public int getHomeRow() {
        return homeRow;
    }

    /**
     * Returns the column of the player's home in the full 15x15 world.
     *
     * @return the home column
     */
    public int getHomeCol() {
        return homeCol;
    }

    /**
     * Returns the distance between the edge of the full 15x15 world and the
     * edge of the accessible world. Subtracting it from a 15x15 coordinate gives
     * the coordinate the player sees.
     *
     * @return the offset
     */
    public int getOffset() {
        return (maxSize - size) / 2;
    }

    /**
     * Sets the accessible size of the world (used when the player ranks up).
     *
     * @param size the new world size
     */
    public void setSize(int size) {
        if (size >= 7 && size <= maxSize) {
            this.size = size;
        }
    }

    /**
     * Checks whether a tile is inside the accessible part of the world.
     *
     * @param row the row in the full 15x15 world
     * @param col the column in the full 15x15 world
     * @return true if the tile is accessible
     */
    public boolean isAccessible(int row, int col) {
        int offset = getOffset();
        return row >= offset && row < offset + size && col >= offset && col < offset + size;
    }

    /**
     * Checks whether a tile is the player's home.
     *
     * @param row the row in the full 15x15 world
     * @param col the column in the full 15x15 world
     * @return true if the tile is the home tile
     */
    public boolean isHome(int row, int col) {
        return row == homeRow && col == homeCol;
    }

    /**
     * Returns the accessible factory on a tile.
     *
     * @param row the row in the full 15x15 world
     * @param col the column in the full 15x15 world
     * @return the factory, or null if there is no accessible factory there
     */
    public Factory getFactoryAt(int row, int col) {
        for (Factory f : getActiveFactories()) {
            if (f.getRow() == row && f.getCol() == col) {
                return f;
            }
        }
        return null;
    }

    /**
     * Returns the accessible house on a tile.
     *
     * @param row the row in the full 15x15 world
     * @param col the column in the full 15x15 world
     * @return the house, or null if there is no accessible house there
     */
    public House getHouseAt(int row, int col) {
        for (House h : getActiveHouses()) {
            if (h.getRow() == row && h.getCol() == col) {
                return h;
            }
        }
        return null;
    }

    /**
     * Returns the accessible factory or house on a tile.
     *
     * @param row the row in the full 15x15 world
     * @param col the column in the full 15x15 world
     * @return the location, or null if there is no accessible location there
     */
    public Location getLocationAt(int row, int col) {
        Location loc = getFactoryAt(row, col);
        if (loc == null) {
            loc = getHouseAt(row, col);
        }
        return loc;
    }

    /**
     * Returns the factories inside the accessible part of the world.
     *
     * @return the list of accessible factories
     */
    public ArrayList<Factory> getActiveFactories() {
        ArrayList<Factory> active = new ArrayList<Factory>();
        for (Factory f : factories) {
            if (isAccessible(f.getRow(), f.getCol())) {
                active.add(f);
            }
        }
        return active;
    }

    /**
     * Returns the houses inside the accessible part of the world.
     *
     * @return the list of accessible houses
     */
    public ArrayList<House> getActiveHouses() {
        ArrayList<House> active = new ArrayList<House>();
        for (House h : houses) {
            if (isAccessible(h.getRow(), h.getCol())) {
                active.add(h);
            }
        }
        return active;
    }

    /**
     * Finds every factory (accessible or not yet unlocked) that produces a candy.
     *
     * @param type   the candy type
     * @param flavor the flavor; "Any" accepts any flavor of the type
     * @return the list of factories that produce the candy
     */
    public ArrayList<Factory> searchCandy(String type, String flavor) {
        ArrayList<Factory> found = new ArrayList<Factory>();
        for (Factory f : factories) {
            if (f.produces(type, flavor)) {
                found.add(f);
            }
        }
        return found;
    }

    /**
     * Refreshes every factory (refresh event triggered at the start of a new day).
     */
    public void refreshFactories() {
        for (Factory f : factories) {
            f.refresh();
        }
    }

    /**
     * Expands the production grid of every factory.
     *
     * @param gridSize the new production grid size
     */
    public void expandFactoryGrids(int gridSize) {
        for (Factory f : factories) {
            f.expandGrid(gridSize);
        }
    }

    /**
     * Checks whether every house in the world has received its delivery.
     *
     * @return true if all orders are delivered
     */
    public boolean allDelivered() {
        for (House h : houses) {
            if (!h.isDelivered()) {
                return false;
            }
        }
        return true;
    }

    /**
     * Displays the accessible part of the world as a grid, with the player's position.
     * Legend: P = player, ^ = home, F1..FX = factories, A..P = houses, * = delivered house.
     *
     * @param p the player to show on the map
     */
    public void display(Player p) {
        int offset = getOffset();
        System.out.println("World (" + size + "x" + size + ")");
        System.out.print("    ");
        for (int c = 0; c < size; c++) {
            System.out.printf("%-4d", c);
        }
        System.out.println();

        for (int r = offset; r < offset + size; r++) {
            System.out.printf("%-4d", r - offset);
            for (int c = offset; c < offset + size; c++) {
                String cell = ".";
                Factory f = getFactoryAt(r, c);
                House h = getHouseAt(r, c);
                if (isHome(r, c)) {
                    cell = "^";
                } else if (f != null) {
                    cell = "F" + f.getName().substring(f.getName().length() - 1);
                } else if (h != null) {
                    cell = h.getName().substring(h.getName().length() - 1);
                    if (h.isDelivered()) {
                        cell = cell + "*";
                    }
                }
                if (p.getRow() == r && p.getCol() == c) {
                    cell = "P";
                }
                System.out.printf("%-4s", cell);
            }
            System.out.println();
        }
        System.out.println("Legend: P = you, ^ = home, F# = factory, letter = house, * = already delivered");
        System.out.println("You are at (" + (p.getRow() - offset) + ", " + (p.getCol() - offset) + ")");
    }

    /**
     * Creates the 10 factories from Appendix C, using their final 15x15 coordinates.
     */
    private void setupFactories() {
        String[] basic = {"Ube", "Mango", "Macapuno", "Pandan"};
        String[] all = {"Ube", "Mango", "Macapuno", "Pandan", "Tablea", "Jackfruit", "Durian"};
        String[] rare = {"Macapuno", "Pandan", "Jackfruit", "Durian"};
        String[] jfDr = {"Jackfruit", "Durian"};
        String[] ubMg = {"Ube", "Mango"};

        Factory f1 = new Factory("Factory 1", 4, 10, 6);
        f1.addProduct("Candy Corn", "");
        for (String fl : basic) { f1.addProduct("Lollipop", fl); }

        Factory f2 = new Factory("Factory 2", 10, 4, 6);
        for (String fl : basic) { f2.addProduct("Gummy", fl); }
        for (String fl : basic) { f2.addProduct("Marshmallow", fl); }

        Factory f3 = new Factory("Factory 3", 3, 3, 6);
        for (String fl : basic) { f3.addProduct("Pastillas", fl); }
        for (String fl : basic) { f3.addProduct("Yema", fl); }
        for (String fl : basic) { f3.addProduct("Polvoron", fl); }

        Factory f4 = new Factory("Factory 4", 12, 12, 6);
        String[] tableaTypes = {"Gummy", "Lollipop", "Marshmallow", "Pastillas", "Yema", "Polvoron"};
        for (String t : tableaTypes) { f4.addProduct(t, "Tablea"); }

        Factory f5 = new Factory("Factory 5", 1, 11, 6);
        for (String fl : jfDr) { f5.addProduct("Gummy", fl); }
        for (String fl : jfDr) { f5.addProduct("Lollipop", fl); }
        for (String fl : jfDr) { f5.addProduct("Marshmallow", fl); }

        Factory f6 = new Factory("Factory 6", 13, 7, 6);
        for (String fl : all) { f6.addProduct("Lollipop", fl); }

        Factory f7 = new Factory("Factory 7", 6, 13, 6);
        for (String fl : all) { f7.addProduct("Gummy", fl); }

        Factory f8 = new Factory("Factory 8", 7, 1, 6);
        for (String fl : all) { f8.addProduct("Marshmallow", fl); }

        Factory f9 = new Factory("Factory 9", 0, 0, 6);
        f9.addProduct("Candy Corn", "");
        f9.addProduct("Candy Cane", "");
        for (String fl : ubMg) { f9.addProduct("Pastillas", fl); }
        for (String fl : ubMg) { f9.addProduct("Yema", fl); }
        for (String fl : ubMg) { f9.addProduct("Polvoron", fl); }

        Factory fx = new Factory("Factory X", 14, 2, 6);
        for (String fl : rare) { fx.addProduct("Pastillas", fl); }
        for (String fl : rare) { fx.addProduct("Yema", fl); }
        for (String fl : rare) { fx.addProduct("Polvoron", fl); }

        factories.add(f1);
        factories.add(f2);
        factories.add(f3);
        factories.add(f4);
        factories.add(f5);
        factories.add(f6);
        factories.add(f7);
        factories.add(f8);
        factories.add(f9);
        factories.add(fx);

        refreshFactories();
    }

    /**
     * Creates the 16 houses and their orders from Appendix D, using their final 15x15 coordinates.
     */
    private void setupHouses() {
        House a = new House("House A", 5, 5, 100);
        a.addItem("Candy Corn", "", 4);
        a.addItem("Gummy", "Any", 2);
        a.addItem("Lollipop", "Any", 2);
        a.addItem("Marshmallow", "Any", 2);

        House b = new House("House B", 9, 6, 150);
        b.addItem("Candy Corn", "", 15);

        House c = new House("House C", 7, 10, 250);
        c.addItem("Gummy", "Any", 5);
        c.addItem("Marshmallow", "Any", 5);
        c.addItem("Pastillas", "Any", 5);
        c.addItem("Yema", "Any", 5);
        c.addItem("Polvoron", "Any", 5);

        House d = new House("House D", 11, 9, 400);
        d.addItem("Candy Corn", "", 5);
        d.addItem("Candy Cane", "", 5);
        d.addItem("Pastillas", "Any", 10);
        d.addItem("Yema", "Any", 10);
        d.addItem("Polvoron", "Any", 10);

        House e = new House("House E", 2, 8, 300);
        e.addItem("Candy Corn", "", 10);
        e.addItem("Yema", "Any", 5);
        e.addItem("Pastillas", "Any", 5);
        e.addItem("Lollipop", "Ube", 5);
        e.addItem("Lollipop", "Macapuno", 5);

        House f = new House("House F", 12, 3, 300);
        f.addItem("Gummy", "Tablea", 7);
        f.addItem("Marshmallow", "Tablea", 7);
        f.addItem("Pastillas", "Tablea", 8);
        f.addItem("Polvoron", "Tablea", 8);

        House g = new House("House G", 6, 2, 400);
        g.addItem("Pastillas", "Any", 20);
        g.addItem("Pastillas", "Durian", 10);
        g.addItem("Pastillas", "Jackfruit", 10);

        House h = new House("House H", 8, 12, 300);
        h.addItem("Polvoron", "Any", 10);
        h.addItem("Yema", "Any", 5);
        h.addItem("Pastillas", "Any", 5);
        h.addItem("Gummy", "Mango", 5);
        h.addItem("Marshmallow", "Pandan", 5);

        House i = new House("House I", 1, 4, 450);
        i.addItem("Lollipop", "Jackfruit", 9);
        i.addItem("Lollipop", "Durian", 9);
        i.addItem("Lollipop", "Pandan", 9);
        i.addItem("Lollipop", "Ube", 9);
        i.addItem("Lollipop", "Macapuno", 9);

        House j = new House("House J", 4, 1, 350);
        j.addItem("Candy Corn", "", 5);
        j.addItem("Marshmallow", "Mango", 6);
        j.addItem("Yema", "Mango", 7);
        j.addItem("Pastillas", "Mango", 8);
        j.addItem("Gummy", "Mango", 9);

        House k = new House("House K", 10, 1, 400);
        k.addItem("Gummy", "Ube", 10);
        k.addItem("Gummy", "Mango", 10);
        k.addItem("Gummy", "Macapuno", 10);
        k.addItem("Gummy", "Pandan", 10);

        House l = new House("House L", 13, 6, 300);
        l.addItem("Pastillas", "Ube", 10);
        l.addItem("Yema", "Ube", 10);
        l.addItem("Polvoron", "Ube", 10);

        House m = new House("House M", 13, 13, 300);
        m.addItem("Pastillas", "Pandan", 10);
        m.addItem("Yema", "Pandan", 10);
        m.addItem("Polvoron", "Pandan", 10);

        House n = new House("House N", 3, 14, 250);
        n.addItem("Candy Cane", "", 16);
        n.addItem("Polvoron", "Jackfruit", 3);
        n.addItem("Polvoron", "Durian", 3);
        n.addItem("Lollipop", "Tablea", 3);

        House o = new House("House O", 14, 0, 1000);
        o.addItem("Candy Cane", "", 100);

        House p = new House("House P", 14, 10, 250);
        p.addItem("Candy Corn", "", 5);
        p.addItem("Candy Cane", "", 5);
        p.addItem("Pastillas", "Macapuno", 5);
        p.addItem("Yema", "Macapuno", 5);
        p.addItem("Polvoron", "Macapuno", 5);

        houses.add(a);
        houses.add(b);
        houses.add(c);
        houses.add(d);
        houses.add(e);
        houses.add(f);
        houses.add(g);
        houses.add(h);
        houses.add(i);
        houses.add(j);
        houses.add(k);
        houses.add(l);
        houses.add(m);
        houses.add(n);
        houses.add(o);
        houses.add(p);
    }
}
