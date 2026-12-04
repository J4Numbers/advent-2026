package uk.j4numbers.adventofcode.day4.puzzle;

import java.util.List;
import java.util.stream.IntStream;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import uk.j4numbers.adventofcode.day4.utils.InputUtils;

/**
 * Puzzle class for doing our matching algorithm
 */
public class PatternMatcher {
    /**
     * Log instance to use when logging out information to the terminal
     */
    private static final Logger log = LoggerFactory.getLogger(PatternMatcher.class);

    /**
     * Run a test on whether a pattern of length x is possible when applied to
     * the provided string.
     *
     * @param matchString The string to match a potential pattern with
     * @param patternLength The length of the pattern we're going to trial
     * @return Whether that pattern is possible or not
     */
    public boolean testPatternLengthPossible(final String matchString, final int patternLength) {
        final List<List<Character>> slicedString = InputUtils.sliceStringVertically(matchString, patternLength);
        log.debug("Testing input string {} for pattern of length {}",
                matchString, patternLength);

        // With the sliced list of characters, a pattern is only possible if all lists
        // contain at most one distinct element which is not '?'
        return slicedString.stream()
                .allMatch(
                        slice -> slice.stream()
                                .distinct()
                                .filter(c -> c != '?')
                                .count() < 2);
    }

    /**
     * Given a string, find the minimum pattern length which is valid for that
     * string.
     *
     * @param matchString The string we want to know the minimum pattern length
     * for
     * @return The minimum pattern length which can then repeat through the
     * string
     */
    public int findMinimalPatternLength(final String matchString) {
        // Find the first item in the pattern length range which is a repeating
        // pattern length. Lazy loading means that the filter only happens until
        // it finds the first element returning true.
        final int minLength = IntStream.range(1, matchString.length())
                .filter(len -> testPatternLengthPossible(matchString, len))
                .findFirst()
                .orElse(matchString.length());
        log.debug("Discovered input string {} had minimum pattern length of {}",
                matchString, minLength);
        return minLength;
    }
}
