package uk.j4numbers.adventofcode.day4;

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
import uk.j4numbers.adventofcode.day4.puzzle.PatternMatcher;
import uk.j4numbers.adventofcode.day4.utils.FileIO;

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
     * Static option for the collapse flag
     */
    private static final Option COLLAPSE_FLAG = Option.builder()
            .argName("collapse")
            .longOpt("collapse")
            .hasArg(false)
            .desc("A flag to enable collapse mode for the input file")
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
        opts.addOption(COLLAPSE_FLAG);

        final CommandLineParser parser = new DefaultParser();
        try {
            CommandLine line = parser.parse(opts, args);

            // If we've been given an input flag to act on
            if (line.hasOption(INPUT_OPT)) {
                final String fileToRead = line.getOptionValue(INPUT_OPT);

                final FileIO fileIo = new FileIO();
                final PatternMatcher matcher = new PatternMatcher();

                // Retrieve the instructions from that file...
                final List<String> instructions = fileIo.retrieveFile(fileToRead);
                logger.info("Discovered {} lines from the input file", instructions.size());

                // If we're running part two...
                if (line.hasOption(COLLAPSE_FLAG)) {
                    logger.info("Collapsing all lines into one...");
                    // Collapse all the lines into one and replace the contents of our instruction
                    // list with the newly built string
                    final String longInstr = instructions.stream()
                            .reduce("", (ongoing, current) -> ongoing + current);
                    instructions.clear();
                    instructions.add(longInstr);
                }

                // Iterate through the list of instructions we've been given to discover the
                // minimal pattern length for all of them
                int minimalPatternLength = instructions.stream()
                        .map(matcher::findMinimalPatternLength)
                        .mapToInt(Integer::intValue)
                        .sum();
                logger.info("Total minimal pattern lengths was {}", minimalPatternLength);

            } else {
                // If we were not given an input option, then show the help text
                HelpFormatter formatter = HelpFormatter.builder().get();
                formatter.printHelp("advent-2026-day-04", "", opts, "", true);
            }
        } catch (ParseException pe) {
            logger.error("Parsing of CLI args failed", pe);
        } catch (IOException ioe) {
            logger.error("Unable to print to console", ioe);
        }
    }
}
