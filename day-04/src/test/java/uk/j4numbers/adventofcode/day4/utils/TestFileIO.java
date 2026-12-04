package uk.j4numbers.adventofcode.day4.utils;

import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class TestFileIO {

    private FileIO classUnderTest;

    @BeforeEach
    public void beforeEach() {
        classUnderTest = new FileIO();
    }

    @Test
    public void testFileCheckForExistenceReturnsTrueOnFoundFile() {
        final String fileName = "src/test/resources/test-file-one.txt";

        final boolean discoveredFile = classUnderTest.testFileExists(fileName);

        Assertions.assertTrue(discoveredFile);
    }

    @Test
    public void testFileCheckForExistenceReturnsFalseOnMissingFile() {
        final String fileName = "src/test/resources/test-file-missing.txt";

        final boolean discoveredFile = classUnderTest.testFileExists(fileName);

        Assertions.assertFalse(discoveredFile);
    }

    @Test
    public void testFileCheckForExistenceReturnsFalseOnFoundDirectory() {
        final String fileName = "src/test/resources";

        final boolean discoveredFile = classUnderTest.testFileExists(fileName);

        Assertions.assertFalse(discoveredFile);
    }

    @Test
    public void testReadingEmptyFileReturnsArrayOfOneLine() {
        final List<String> expectedReturn = Collections.emptyList();
        final String fileName = "src/test/resources/test-file-blank.txt";

        final List<String> fileContents = classUnderTest.retrieveFile(fileName);

        Assertions.assertArrayEquals(fileContents.toArray(), expectedReturn.toArray());
    }

    @Test
    public void testReadingFileWithSeveralLinesReturnsTheirContents() {
        final List<String> expectedReturn = List.of(
                "rgbrgbrgbr", "?rv", "o??v???y",
                "??bg?v??", "??b?????", "???"
        );
        final String fileName = "src/test/resources/test-file-one.txt";

        final List<String> fileContents = classUnderTest.retrieveFile(fileName);

        Assertions.assertArrayEquals(fileContents.toArray(), expectedReturn.toArray());
    }

}
