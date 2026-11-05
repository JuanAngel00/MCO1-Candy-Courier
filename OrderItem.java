/**
 * Candy Courier - CCPROG3 Machine Project (MCO1)
 *
 * The OrderItem class represents one line of a house's order,
 * e.g. "2x Gummy (any flavor)" or "5x Lollipop (Ube)".
 * OrderItems are created by and belong to a House.
 */
public class OrderItem {

    /** The type of candy ordered, e.g. "Gummy". */
    private String type;

    /** The flavor ordered: a specific flavor, "Any" for any flavor, or "" for candies without flavor. */
    private String flavor;

    /** How many candies of this kind are ordered. */
    private int quantity;

    /**
     * Creates an order item.
     *
     * @param type     the type of candy ordered
     * @param flavor   the flavor ordered ("Any" for any flavor, "" if the candy has no flavor)
     * @param quantity how many candies are ordered
     */
    public OrderItem(String type, String flavor, int quantity) {
        this.type = type;
        this.flavor = flavor;
        this.quantity = quantity;
    }

    /**
     * Returns the candy type ordered.
     *
     * @return the candy type
     */
    public String getType() {
        return type;
    }

    /**
     * Returns the flavor ordered.
     *
     * @return the flavor, "Any", or "" for flavorless candies
     */
    public String getFlavor() {
        return flavor;
    }

    /**
     * Returns the quantity ordered.
     *
     * @return the quantity
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Checks whether this order item accepts any flavor of its candy type.
     *
     * @return true if any flavor is accepted
     */
    public boolean isAnyFlavor() {
        return flavor.equals("Any");
    }

    /**
     * Checks whether a given candy can be used to fill this order item.
     *
     * @param c the candy to check
     * @return true if the candy's type matches and its flavor is accepted
     */
    public boolean matches(Candy c) {
        if (c == null || !c.getType().equals(type)) {
            return false;
        }
        return isAnyFlavor() || c.getFlavor().equals(flavor);
    }

    /**
     * Returns a readable version of the order item, e.g. "2x Gummy (any flavor)".
     *
     * @return the order item as text
     */
    @Override
    public String toString() {
        if (isAnyFlavor()) {
            return quantity + "x " + type + " (any flavor)";
        } else if (flavor.isEmpty()) {
            return quantity + "x " + type;
        }
        return quantity + "x " + type + " (" + flavor + ")";
    }
}
