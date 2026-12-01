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
import uk.j4numbers.adventofcode.day2.utils.FileIO;

public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    private static final Option INPUT_OPT = Option.builder()
            .argName("input")
            .option("i")
            .longOpt("input")
            .hasArg(true)
            .desc("The input file to read in")
            .get();

    static void main(String[] args) {
        final Options opts = new Options();
        opts.addOption(INPUT_OPT);

        final CommandLineParser parser = new DefaultParser();
        try {
            CommandLine line = parser.parse(opts, args);
            if (line.hasOption(INPUT_OPT)) {
                final String fileToRead = line.getOptionValue(INPUT_OPT);

                final FileIO fileIo = new FileIO();

                final List<String> fileLines = fileIo.retrieveFile(fileToRead);
                logger.info(fileLines.toString());
            } else {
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
