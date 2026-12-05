package uk.j4numbers.adventofcode.day5

import io.github.oshai.kotlinlogging.KotlinLogging
import uk.j4numbers.adventofcode.day5.puzzle.CombinationRunner
import uk.j4numbers.adventofcode.day5.utils.FileIO
import uk.j4numbers.adventofcode.day5.utils.PuzzleTranslate
import java.io.File

val logger = KotlinLogging.logger {}

/**
 * Basic function to set up expectations for any inbound args this program needs
 */
fun testArgs(args: Array<String>) {
    require(args.isNotEmpty()) { "Number of arguments must be at least 2." };
    require(File(args[0]).exists()) { "Please provide a file that exists" }
    require(listOf("limit", "total").contains(args[1])) { "Mode must be set to 'limit' or 'total'" }
    if (args[1] == "limit") {
        require(args[2].toIntOrNull() != null) { "Please ensure the third option is a number." }
        require(args[2].toInt() > 0) { "Please ensure the third option is a number above 0." }
    }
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
    val puzzleRunner = CombinationRunner();

    val instructionSet = puzzleTranslator.convertInputToInstructionSet(fileContents)
    logger.info { "Discovered ${instructionSet.size} instructions in input file" }

    if (args[1] == "limit") {
        val instrLimit = args[2]
        logger.info { "Running program in limit mode with at most $instrLimit instructions to run" }
        val discoveredTargets = puzzleRunner.generateAllPossibleTargets(instructionSet, 3)
        logger.info { "Discovered ${discoveredTargets.size} possible end states after $instrLimit instructions" }
        logger.info { "Total of all discovered targets is ${discoveredTargets.sum()}"}
    } else {
        logger.info { "Running program in unlimited mode to find all possible number combinations" }
        val discoveredTargets = puzzleRunner.calculateExhaustiveTargets(instructionSet)
        logger.info { "Discovered ${discoveredTargets.size} possible end states" }
        logger.info { "Total of all discovered targets is ${discoveredTargets.sum()}"}
    }
}
