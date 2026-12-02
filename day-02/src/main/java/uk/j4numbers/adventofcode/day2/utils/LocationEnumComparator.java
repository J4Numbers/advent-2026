package uk.j4numbers.adventofcode.day2.utils;

import java.util.Comparator;
import uk.j4numbers.adventofcode.day2.enums.LocationEnum;

/**
 * Basic comparator for the location enums to allow them to be sorted
 * in value order.
 */
public class LocationEnumComparator implements Comparator<LocationEnum> {
    /**
     * Compare two enums positions against one another
     *
     * @param o1 the first object to be compared.
     * @param o2 the second object to be compared.
     * @return A value representing how higher positions come first in the list
     */
    @Override
    public int compare(LocationEnum o1, LocationEnum o2) {
        return o2.position - o1.position;
    }
}
