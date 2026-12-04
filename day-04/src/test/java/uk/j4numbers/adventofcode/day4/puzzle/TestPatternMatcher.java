package uk.j4numbers.adventofcode.day4.puzzle;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestPatternMatcher {
    private PatternMatcher classUnderTest;

    @BeforeEach
    public void beforeEach() {
        classUnderTest = new PatternMatcher();
    }

    @Test
    public void testTestPatternLengthReturnsFalseWhenPatternSizeIsNotPossible() {
        final String matchString = "rgbrgb";
        final int patternLengthToTest = 4;

        final boolean returnedMatch = classUnderTest.testPatternLengthPossible(matchString, patternLengthToTest);

        Assertions.assertFalse(returnedMatch);
    }

    @Test
    public void testTestPatternLengthReturnsTrueWhenLengthIsFullString() {
        final String matchString = "rgbrgb";
        final int patternLengthToTest = 6;

        final boolean returnedMatch = classUnderTest.testPatternLengthPossible(matchString, patternLengthToTest);

        Assertions.assertTrue(returnedMatch);
    }

    @Test
    public void testTestPatternLengthReturnsTrueOnWildcardMatch() {
        final String matchString = "r?b?gb";
        final int patternLengthToTest = 3;

        final boolean returnedMatch = classUnderTest.testPatternLengthPossible(matchString, patternLengthToTest);

        Assertions.assertTrue(returnedMatch);
    }

    @Test
    public void testTestPatternLengthReturnsTrueOnMinimalMatch() {
        final String matchString = "rgbrgb";
        final int patternLengthToTest = 3;

        final boolean returnedMatch = classUnderTest.testPatternLengthPossible(matchString, patternLengthToTest);

        Assertions.assertTrue(returnedMatch);
    }

    @Test
    public void testBuildingPatternStringCreatesFullPatternForNonRepeatingString() {
        final String matchString = "roygbv";
        final int expectedPatternLen = 6;

        final int returnedPatternLen = classUnderTest.findMinimalPatternLength(matchString);

        Assertions.assertEquals(expectedPatternLen, returnedPatternLen);
    }

    @Test
    public void testBuildingPatternStringRemovesRepeatingSegmentFromString() {
        final String matchString = "rgbrgbrgb";
        final int expectedPatternLen = 3;

        final int returnedPatternLen = classUnderTest.findMinimalPatternLength(matchString);

        Assertions.assertEquals(expectedPatternLen, returnedPatternLen);
    }

    @Test
    public void testBuildingPatternStringInfersMissingRepeatingPattern() {
        final String matchString = "?rv";
        final int expectedPatternLen = 2;

        final int returnedPatternLen = classUnderTest.findMinimalPatternLength(matchString);

        Assertions.assertEquals(expectedPatternLen, returnedPatternLen);
    }

    @Test
    public void testBuildingPatternStringCreatesMinimalPatternForWildcardString() {
        final String matchString = "??????";
        final int expectedPatternLen = 1;

        final int returnedPatternLen = classUnderTest.findMinimalPatternLength(matchString);

        Assertions.assertEquals(expectedPatternLen, returnedPatternLen);
    }

    @Test
    public void testBuildingPatternStringCreatesPartialMatchPatternWithWildcardString() {
        final String matchString = "???r??";
        final int expectedPatternLen = 1;

        final int returnedPatternLen = classUnderTest.findMinimalPatternLength(matchString);

        Assertions.assertEquals(expectedPatternLen, returnedPatternLen);
    }
}
