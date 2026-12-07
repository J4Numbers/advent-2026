package uk.j4numbers.adventofcode.day7.utils

import io.github.oshai.kotlinlogging.KotlinLogging
import java.io.File
import java.io.InputStream

/**
 * File IO class to deal with the ingestion of data into the program
 */
class FileIO {
    private val logger = KotlinLogging.logger {}

    /**
     * Run a test on whether the file we've been provided exists and is accessible
     * as a file
     *
     * @param inputFile The path to the input file we're checking the existence of
     * @return Whether that path points to an existing file
     */
    fun testFileExists(inputFile: String): Boolean {
        val fileUnderTest = File(inputFile)
        return fileUnderTest.exists() && fileUnderTest.isFile()
    }

    /**
     * Read in the lines of a provided file to this program
     *
     * @param inputFile The path to the input file we're reading in
     * @return The contents of the provided file in a line-by-line list
     */
    fun readFile(inputFile: String): List<String> {
        val readLines = ArrayList<String>()

        if (testFileExists(inputFile)) {
            logger.debug { "Reading $inputFile..." };
            val inputStream: InputStream = File(inputFile).inputStream()

            inputStream.bufferedReader().forEachLine { line ->
                readLines.add(line)
            }
        } else {
            logger.warn { "File $inputFile did not exist" }
        }

        return readLines
    }
}
