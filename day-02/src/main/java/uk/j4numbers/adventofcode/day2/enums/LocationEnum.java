package uk.j4numbers.adventofcode.day2.enums;

/**
 * Enum class for the instruction set we receive which details the locations we need
 * to travel to.
 */
public enum LocationEnum {
    R("r", 6),
    O("o", 1),
    Y("y", 2),
    G("g", 3),
    B("b", 4),
    V("v", 5);

    /**
     * The text label in the file associated with the position
     */
    public final String label;

    /**
     * The relative value of the position in order
     */
    public final Integer position;

    /**
     * Simple constructor
     *
     * @param label Label of the instruction
     * @param position Value of the instruction
     */
    LocationEnum(final String label, final Integer position) {
        this.label = label;
        this.position = position;
    }

    @Override
    public String toString() {
        return String.format("LocationEnum(%s,%d)", this.label, this.position);
    }

    /**
     * Reverse lookup for the Enum from a given char value in a text file.
     *
     * @param lookup The character we're looking up
     * @return The Enum which matches the provided char - throws otherwise
     */
    public static LocationEnum fromChar(final char lookup) {
        LocationEnum locator = switch (lookup) {
            case 'r' -> R;
            case 'o' -> O;
            case 'y' -> Y;
            case 'g' -> G;
            case 'b' -> B;
            case 'v' -> V;
            default -> null;
        };
        if (locator == null) {
            throw new RuntimeException(String.format("Unexpected value passed to location lookup: %s", lookup));
        }
        return locator;
    }
}
