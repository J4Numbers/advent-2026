package uk.j4numbers.adventofcode.day5.utils

import io.github.oshai.kotlinlogging.KotlinLogging
import java.io.File
import java.io.InputStream

class FileIO {
    private val logger = KotlinLogging.logger {}

    fun testFileExists(inputFile: String): Boolean {
        val fileUnderTest = File(inputFile)
        return fileUnderTest.exists() && fileUnderTest.isFile()
    }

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
