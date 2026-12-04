package uk.j4numbers.adventofcode.day4.utils;

import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TestInputUtils {
    @Test
    public void testSliceStringVerticallyReturnsOneListForSingleSlice() {
        final String inputString = "rgbrgb";
        final int sliceSize = 1;
        final List<List<Character>> expectedCharLists = List.of(
                List.of('r', 'g', 'b', 'r', 'g', 'b')
        );

        final List<List<Character>> returnedCharLists = InputUtils
                .sliceStringVertically(inputString, sliceSize);

        Assertions.assertEquals(expectedCharLists, returnedCharLists);
    }

    @Test
    public void testSliceStringVerticallyReturnsAlternatingListsForMultiSlice() {
        final String inputString = "rgbrgb";
        final int sliceSize = 2;
        final List<List<Character>> expectedCharLists = List.of(
                List.of('r', 'b', 'g'),
                List.of('g', 'r', 'b')
        );

        final List<List<Character>> returnedCharLists = InputUtils
                .sliceStringVertically(inputString, sliceSize);

        Assertions.assertEquals(expectedCharLists, returnedCharLists);
    }

    @Test
    public void testSliceStringVerticallyReturnsFurtherAlternatingForHigherNumberSlices() {
        final String inputString = "rgbrgb";
        final int sliceSize = 4;
        final List<List<Character>> expectedCharLists = List.of(
                List.of('r', 'g'), List.of('g', 'b'),
                List.of('b'), List.of('r')
        );

        final List<List<Character>> returnedCharLists = InputUtils
                .sliceStringVertically(inputString, sliceSize);

        Assertions.assertEquals(expectedCharLists, returnedCharLists);
    }

}
