package uk.j4numbers.adventofcode.day2.enums;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class TestLocationEnum {
    @Test
    public void testLocationEnumResolvesStringCorrectly() {
        final LocationEnum returned = LocationEnum.fromChar('r');
        Assertions.assertEquals(LocationEnum.R, returned);
    }

    @Test
    public void testLocationEnumThrowsExceptionOnUnknownTile() {
        Assertions.assertThrows(RuntimeException.class, () -> LocationEnum.fromChar('x'));
    }
}
