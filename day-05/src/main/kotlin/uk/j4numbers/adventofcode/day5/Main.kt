package uk.j4numbers.adventofcode.day5

import io.github.oshai.kotlinlogging.KotlinLogging
import uk.j4numbers.adventofcode.day5.utils.FileIO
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
    logger.info { "Discovered ${fileContents.size} lines in the input file"}
}
