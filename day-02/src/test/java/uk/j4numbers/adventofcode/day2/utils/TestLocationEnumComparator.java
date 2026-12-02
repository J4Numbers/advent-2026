package uk.j4numbers.adventofcode.day2.utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uk.j4numbers.adventofcode.day2.enums.LocationEnum;

public class TestLocationEnumComparator {

    private LocationEnumComparator classUnderTest;

    @BeforeEach
    public void beforeEach() {
        classUnderTest = new LocationEnumComparator();
    }

    @Test
    public void testOrderingEmptyListReturnsNothing() {
        final List<LocationEnum> listToSort = new ArrayList<>();
        final List<LocationEnum> expectedList = new ArrayList<>();

        listToSort.sort(classUnderTest);

        Assertions.assertArrayEquals(expectedList.toArray(), listToSort.toArray());
    }

    @Test
    public void testOrderingSingleListReturnsSameOrder() {
        final List<LocationEnum> listToSort = new ArrayList<>(List.of(LocationEnum.R));
        final List<LocationEnum> expectedList = List.of(LocationEnum.R);

        listToSort.sort(classUnderTest);

        Assertions.assertArrayEquals(expectedList.toArray(), listToSort.toArray());
    }

    @Test
    public void testOrderingListOfOrderedItemsRemainsTheSame() {
        final List<LocationEnum> listToSort = new ArrayList<>(List.of(
                LocationEnum.R, LocationEnum.V, LocationEnum.B,
                LocationEnum.G, LocationEnum.Y, LocationEnum.O
        ));
        final List<LocationEnum> expectedList = List.of(
                LocationEnum.R, LocationEnum.V, LocationEnum.B,
                LocationEnum.G, LocationEnum.Y, LocationEnum.O
        );

        listToSort.sort(classUnderTest);

        Assertions.assertArrayEquals(expectedList.toArray(), listToSort.toArray());
    }

    @Test
    public void testReverseOrderedListIsReordered() {
        final List<LocationEnum> listToSort = new ArrayList<>(List.of(
                LocationEnum.O, LocationEnum.Y, LocationEnum.G,
                LocationEnum.B, LocationEnum.V, LocationEnum.R
        ));
        final List<LocationEnum> expectedList = List.of(
                LocationEnum.R, LocationEnum.V, LocationEnum.B,
                LocationEnum.G, LocationEnum.Y, LocationEnum.O
        );

        listToSort.sort(classUnderTest);

        Assertions.assertArrayEquals(expectedList.toArray(), listToSort.toArray());
    }

    @Test
    public void testDuplicateLocationsAreGroupedInOrderedList() {
        final List<LocationEnum> listToSort = new ArrayList<>(List.of(
                LocationEnum.O, LocationEnum.Y, LocationEnum.Y,
                LocationEnum.B, LocationEnum.V, LocationEnum.V
        ));
        final List<LocationEnum> expectedList = List.of(
                LocationEnum.V, LocationEnum.V, LocationEnum.B,
                LocationEnum.Y, LocationEnum.Y, LocationEnum.O
        );

        listToSort.sort(classUnderTest);

        Assertions.assertArrayEquals(expectedList.toArray(), listToSort.toArray());
    }
}
