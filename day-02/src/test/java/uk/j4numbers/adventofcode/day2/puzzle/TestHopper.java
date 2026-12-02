package uk.j4numbers.adventofcode.day2.puzzle;

import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uk.j4numbers.adventofcode.day2.enums.LocationEnum;

public class TestHopper {
    private Hopper classUnderTest;

    @BeforeEach
    public void beforeEach() {
        this.classUnderTest = new Hopper();
    }

    @Test
    public void testHoppingToImmediateNextLocationReturnsOne() {
        final LocationEnum previous = LocationEnum.R;
        final LocationEnum next = LocationEnum.O;
        final Integer expectedHop = 1;

        final Integer returnedHop = this.classUnderTest.calculateHop(previous, next);

        Assertions.assertEquals(expectedHop, returnedHop);
    }

    @Test
    public void testHoppingToLastLocationReturnsFive() {
        final LocationEnum previous = LocationEnum.R;
        final LocationEnum next = LocationEnum.V;
        final Integer expectedHop = 5;

        final Integer returnedHop = this.classUnderTest.calculateHop(previous, next);

        Assertions.assertEquals(expectedHop, returnedHop);
    }

    @Test
    public void testHoppingToDuplicateLocationReturnsSix() {
        final LocationEnum previous = LocationEnum.R;
        final LocationEnum next = LocationEnum.R;
        final Integer expectedHop = 6;

        final Integer returnedHop = this.classUnderTest.calculateHop(previous, next);

        Assertions.assertEquals(expectedHop, returnedHop);
    }

    @Test
    public void testHoppingToPriorLocationReturnsFive() {
        final LocationEnum previous = LocationEnum.O;
        final LocationEnum next = LocationEnum.R;
        final Integer expectedHop = 5;

        final Integer returnedHop = this.classUnderTest.calculateHop(previous, next);

        Assertions.assertEquals(expectedHop, returnedHop);
    }

    @Test
    public void testCalculateTotalJourneyReturnsNothingForNoInstructions() {
        final List<LocationEnum> instructions = Collections.emptyList();
        final Integer expectedJourney = 0;

        final Integer returnedJourney = this.classUnderTest.calculateTotalJourney(instructions);

        Assertions.assertEquals(expectedJourney, returnedJourney);
    }

    @Test
    public void testCalculateTotalJourneyStartsFromRLocation() {
        final List<LocationEnum> instructions = List.of(
                LocationEnum.O
        );
        final Integer expectedJourney = 1;

        final Integer returnedJourney = this.classUnderTest.calculateTotalJourney(instructions);

        Assertions.assertEquals(expectedJourney, returnedJourney);
    }

    @Test
    public void testCalculateTotalJourneyTotalsMultipleInstructions() {
        final List<LocationEnum> instructions = List.of(
                LocationEnum.R, LocationEnum.R
        );
        final Integer expectedJourney = 12;

        final Integer returnedJourney = this.classUnderTest.calculateTotalJourney(instructions);

        Assertions.assertEquals(expectedJourney, returnedJourney);
    }

    @Test
    public void testCalculateTotalJourneyIsAccurateForLongerInstruction() {
        final List<LocationEnum> instructions = List.of(
                LocationEnum.O, LocationEnum.B,
                LocationEnum.B, LocationEnum.V,
                LocationEnum.B
        );
        final Integer expectedJourney = 16;

        final Integer returnedJourney = this.classUnderTest.calculateTotalJourney(instructions);

        Assertions.assertEquals(expectedJourney, returnedJourney);
    }
}
