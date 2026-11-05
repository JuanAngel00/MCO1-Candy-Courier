/**
 * Candy Courier - CCPROG3 Machine Project (MCO1)
 *
 * The Candy class represents a single piece of candy in the game.
 * A candy has a type (e.g. Gummy) and may or may not have a flavor
 * (e.g. Ube). Candy Corn and Candy Cane have no flavor.
 * One candy occupies exactly one inventory slot or one factory grid slot.
 */
public class Candy {

    /** The type of candy, e.g. "Gummy", "Candy Corn". */
    private String type;

    /** The flavor of the candy, e.g. "Ube"; an empty String if the candy has no flavor. */
    private String flavor;

    /**
     * Creates a flavored candy.
     *
     * @param type   the type of candy
     * @param flavor the flavor of the candy
     */
    public Candy(String type, String flavor) {
        this.type = type;
        this.flavor = flavor;
    }

    /**
     * Creates a candy that has no flavor (e.g. Candy Corn, Candy Cane).
     *
     * @param type the type of candy
     */
    public Candy(String type) {
        this.type = type;
        this.flavor = "";
    }

    /**
     * Returns the type of this candy.
     *
     * @return the candy type
     */
    public String getType() {
        return type;
    }

    /**
     * Returns the flavor of this candy.
     *
     * @return the flavor, or an empty String if it has none
     */
    public String getFlavor() {
        return flavor;
    }

    /**
     * Checks whether this candy has a flavor.
     *
     * @return true if the candy has a flavor, false otherwise
     */
    public boolean hasFlavor() {
        return !flavor.isEmpty();
    }

    /**
     * Checks if this candy is the same kind (same type and same flavor) as another candy.
     *
     * @param c the other candy to compare with
     * @return true if both candies have the same type and flavor
     */
    public boolean isSameAs(Candy c) {
        return c != null && type.equals(c.getType()) && flavor.equals(c.getFlavor());
    }

    /**
     * Returns a short code used when displaying the factory grid,
     * e.g. "GUM-UB" for Ube Gummy or "CRN" for Candy Corn.
     *
     * @return the short display code of the candy
     */
    public String getCode() {
        String typeCode;
        switch (type) {
            case "Candy Corn":  typeCode = "CRN"; break;
            case "Candy Cane":  typeCode = "CNE"; break;
            case "Gummy":       typeCode = "GUM"; break;
            case "Lollipop":    typeCode = "LOL"; break;
            case "Marshmallow": typeCode = "MSH"; break;
            case "Pastillas":   typeCode = "PAS"; break;
            case "Yema":        typeCode = "YEM"; break;
            case "Polvoron":    typeCode = "POL"; break;
            default:            typeCode = type.substring(0, Math.min(3, type.length())).toUpperCase();
        }

        if (!hasFlavor()) {
            return typeCode;
        }

        String flavorCode;
        switch (flavor) {
            case "Ube":       flavorCode = "UB"; break;
            case "Mango":     flavorCode = "MG"; break;
            case "Macapuno":  flavorCode = "MC"; break;
            case "Pandan":    flavorCode = "PD"; break;
            case "Tablea":    flavorCode = "TB"; break;
            case "Jackfruit": flavorCode = "JF"; break;
            case "Durian":    flavorCode = "DR"; break;
            default:          flavorCode = flavor.substring(0, Math.min(2, flavor.length())).toUpperCase();
        }
        return typeCode + "-" + flavorCode;
    }

    /**
     * Returns the full name of the candy, e.g. "Gummy (Ube)" or "Candy Corn".
     *
     * @return the readable name of the candy
     */
    @Override
    public String toString() {
        if (hasFlavor()) {
            return type + " (" + flavor + ")";
        }
        return type;
    }
}
