package uk.j4numbers.adventofcode.day5

import io.github.oshai.kotlinlogging.KotlinLogging
import uk.j4numbers.adventofcode.day5.puzzle.CombinationRunner
import uk.j4numbers.adventofcode.day5.utils.FileIO
import uk.j4numbers.adventofcode.day5.utils.PuzzleTranslate
import java.io.File

val logger = KotlinLogging.logger {}

fun testArgs(args: Array<String>) {
    require(args.isNotEmpty()) { "Number of arguments must be at least 1." };
    require(File(args[0]).exists()) { "Please provide a file that exists" }
}

fun main(args: Array<String>) {
    testArgs(args);

    val fileParser = FileIO();

    val fileContents = fileParser.readFile(args[0]);
    logger.info { "Discovered ${fileContents.size} lines in the input file" }

    val puzzleTranslator = PuzzleTranslate();
    val puzzleRunner = CombinationRunner();

    val instructionSet = puzzleTranslator.convertInputToInstructionSet(fileContents)
    logger.info { "Discovered ${instructionSet.size} instructions in input file" }

    val discoveredTargets = puzzleRunner.generateAllPossibleTargets(instructionSet, 3)
    logger.info { "Discovered ${discoveredTargets.size} possible end states after 3 instructions" }
    logger.info { "Total of all discovered targets is ${discoveredTargets.sum()}"}
}
