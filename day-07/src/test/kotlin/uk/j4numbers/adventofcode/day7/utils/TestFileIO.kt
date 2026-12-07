package uk.j4numbers.adventofcode.day7.utils

import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.equals.shouldBeEqual
import io.kotest.matchers.booleans.shouldBeFalse
import io.kotest.matchers.booleans.shouldBeTrue

class TestFileIO: FunSpec ({
    val classUnderTest = FileIO();

    test("Checking a file which does not exist returns false") {
        val fileName = "src/test/resources/missing.txt"

        val fileExists = classUnderTest.testFileExists(fileName)

        fileExists.shouldBeFalse()
    }

    test("Checking a file which is a directory returns false") {
        val fileName = "src/test/resources"

        val fileExists = classUnderTest.testFileExists(fileName)

        fileExists.shouldBeFalse()
    }

    test("Checking a file which does exist returns true") {
        val fileName = "src/test/resources/test-file-blank.txt"

        val fileExists = classUnderTest.testFileExists(fileName)

        fileExists.shouldBeTrue()
    }

    test("Reading a file should return its contents line-by-line") {
        val fileName = "src/test/resources/test-file-one.txt"
        val expectedContents = listOf(
            "A is at 10606,13707",
            "B is +17,-161 from A",
            "C is -91,+60 from D",
            "E is at 10379,13888",
            "G is +0,-0 from H",
            "SHOVEL is between F and C",
            "F is at 9960,13817",
            "D is between E and B",
        )

        val discoveredList = classUnderTest.readFile(fileName)

        discoveredList shouldBeEqual expectedContents
    }

    test("Providing a blank file should return an empty list") {
        val fileName = "src/test/resources/test-file-blank.txt"
        val expectedContents = listOf<String>()

        val discoveredList = classUnderTest.readFile(fileName)

        discoveredList shouldBeEqual expectedContents
    }
})
