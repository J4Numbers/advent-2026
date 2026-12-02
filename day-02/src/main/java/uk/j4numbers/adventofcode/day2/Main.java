package uk.j4numbers.adventofcode.day2;

import java.io.IOException;
import java.util.List;
import org.apache.commons.cli.CommandLine;
import org.apache.commons.cli.CommandLineParser;
import org.apache.commons.cli.DefaultParser;
import org.apache.commons.cli.Option;
import org.apache.commons.cli.Options;
import org.apache.commons.cli.ParseException;
import org.apache.commons.cli.help.HelpFormatter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import uk.j4numbers.adventofcode.day2.enums.LocationEnum;
import uk.j4numbers.adventofcode.day2.puzzle.Hopper;
import uk.j4numbers.adventofcode.day2.utils.FileIO;
import uk.j4numbers.adventofcode.day2.utils.LocationEnumComparator;

/**
 * Entrypoint of the application
 */
public class Main {
    /**
     * Simple logger
     */
    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    /**
     * Static option for the input argument
     */
    private static final Option INPUT_OPT = Option.builder()
            .argName("input")
            .option("i")
            .longOpt("input")
            .hasArg(true)
            .desc("The input file to read in")
            .get();

    /**
     * Static option for the sort flag
     */
    private static final Option SORT_OPT = Option.builder()
            .argName("sort")
            .longOpt("sort")
            .hasArg(false)
            .desc("Enable pre-sorting the instructions before running")
            .get();

    /**
     * Main entrypoint for the program
     *
     * @param args The provided input args to the program
     */
    static void main(String[] args) {
        // Figure out what options we've been given first
        final Options opts = new Options();
        opts.addOption(INPUT_OPT);
        opts.addOption(SORT_OPT);

        final CommandLineParser parser = new DefaultParser();
        try {
            CommandLine line = parser.parse(opts, args);

            // If we've been given an input flag to act on
            if (line.hasOption(INPUT_OPT)) {
                final String fileToRead = line.getOptionValue(INPUT_OPT);

                final FileIO fileIo = new FileIO();
                final Hopper hopper = new Hopper();

                // Retrieve the instructions from that file...
                final List<LocationEnum> instructions = fileIo.retrieveFile(fileToRead);

                // If we've been asked to sort the instructions, then do so
                if (line.hasOption(SORT_OPT)) {
                    instructions.sort(new LocationEnumComparator());
                }

                // And finally figure out what journey we took with those instructions before
                // printing out the result
                final Integer totalJourney = hopper.calculateTotalJourney(instructions);
                logger.info(
                        "Total journey after {} instructions was {} steps",
                        instructions.size(), totalJourney);
            } else {
                // If we were not given an input option, then show the help text
                HelpFormatter formatter = HelpFormatter.builder().get();
                formatter.printHelp("advent-2026-day-02", "", opts, "", true);
            }
        } catch (ParseException pe) {
            logger.error("Parsing of CLI args failed", pe);
        } catch (IOException ioe) {
            logger.error("Unable to print to console", ioe);
        }
    }
}
