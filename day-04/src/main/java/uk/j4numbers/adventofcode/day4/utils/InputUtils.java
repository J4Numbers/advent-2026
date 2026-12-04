package uk.j4numbers.adventofcode.day4.utils;

import java.util.ArrayList;
import java.util.List;

/**
 * Utility class for manipulating our puzzle inputs into different structures.
 */
public class InputUtils {
    /**
     * Slice a puzzle input string into alternating vertical slices along a pattern
     * length.
     *
     * @param inputString The input string we're going to break into slices
     * @param lengths The vertical slices we're going to split our input string
     * into
     * @return A list of lists, for each character a position of a pattern
     * matches against
     */
    public static List<List<Character>> sliceStringVertically(final String inputString, final int lengths) {
        final List<List<Character>> ongoingStrings = new ArrayList<>();

        // Generate x lists, where x is the length of pattern we're trialling
        for (int ptnIdx = 0; ptnIdx < lengths; ++ptnIdx) {
            int idx = ptnIdx;
            final List<Character> idxList = new ArrayList<>();
            // For each list, fill it with all characters that the pattern would
            // match against when applied to the input string
            while (idx < inputString.length()) {
                idxList.add(inputString.charAt(idx));
                idx += lengths;
            }
            ongoingStrings.add(idxList);
        }
        return ongoingStrings;
    }

}
