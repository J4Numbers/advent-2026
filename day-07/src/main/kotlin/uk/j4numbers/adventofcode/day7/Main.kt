package uk.j4numbers.adventofcode.day7

import io.github.oshai.kotlinlogging.KotlinLogging
import uk.j4numbers.adventofcode.day7.puzzle.CriticalPath
import uk.j4numbers.adventofcode.day7.utils.FileIO
import uk.j4numbers.adventofcode.day7.utils.PuzzleTranslate
import java.io.File


val logger = KotlinLogging.logger {}

/**
 * Basic function to set up expectations for any inbound args this program needs
 */
fun testArgs(args: Array<String>) {
    require(args.size > 1) { "Number of arguments must be at least 2." };
    require(File(args[0]).exists()) { "Please provide a file that exists" }
}

/**
 * Main entrypoint for the puzzle runner
 */
fun main(args: Array<String>) {
    testArgs(args);

    val fileParser = FileIO();

    val fileContents = fileParser.readFile(args[0]);
    logger.info { "Discovered ${fileContents.size} lines in the input file" }

    val puzzleTranslator = PuzzleTranslate();
    val criticalPath = CriticalPath();

    val instructionSet = puzzleTranslator.translatePuzzleInputsToAbstractCoordinates(fileContents)
    logger.info { "Discovered ${instructionSet.size} instructions in input file" }

    if (instructionSet.containsKey(args[1])) {
        val detectedCoord = criticalPath.investigateNodeWithinNodeMap(instructionSet, args[1])
        logger.info { "Discovered node ${args[1]} was at location ${detectedCoord.x},${detectedCoord.y}" }
    } else {
        logger.warn { "Inbound instruction set did not contain the key ${args[1]}" }
    }
}
