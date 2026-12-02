package uk.j4numbers.adventofcode.day2.puzzle;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import uk.j4numbers.adventofcode.day2.enums.LocationEnum;

/**
 * Puzzle class for the main logic of this application.
 */
public class Hopper {
    /**
     * Simple logger implementation
     */
    private final Logger logger = LoggerFactory.getLogger(Hopper.class);

    /**
     * Calculate the distance between the current location and the next hop.
     *
     * @param current The current location
     * @param next The provided instruction of the next location to reach
     * @return The distance travelled between the current and the next location
     */
    public Integer calculateHop(final LocationEnum current, final LocationEnum next) {
        if (next.position > current.position) {
            // Simplest case of same order
            return next.position - current.position;
        } else if (next.position < current.position) {
            // Wrap around and start from before
            return next.position - (current.position - 6);
        } else {
            // Straight wrap.
            return 6;
        }
    }

    /**
     * Generate the total journey value for a given list of instructions, assuming
     * we start from R.
     *
     * @param instructionList The list of instructions to follow
     * @return The total journey after following all provided instructions
     */
    public Integer calculateTotalJourney(final List<LocationEnum> instructionList) {
        Integer ongoingJourney = 0;
        LocationEnum currentLocation = LocationEnum.R;

        for (LocationEnum nextInstruction: instructionList) {
            ongoingJourney += this.calculateHop(currentLocation, nextInstruction);
            logger.debug("Started at {}, next instruction was {}, new total of {}",
                    currentLocation, nextInstruction, ongoingJourney);
            currentLocation = nextInstruction;
        }

        return ongoingJourney;
    }
}
