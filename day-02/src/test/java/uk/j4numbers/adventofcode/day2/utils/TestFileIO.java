package uk.j4numbers.adventofcode.day2.utils;

import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import uk.j4numbers.adventofcode.day2.enums.LocationEnum;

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
        final List<LocationEnum> expectedReturn = Collections.emptyList();
        final String fileName = "src/test/resources/test-file-blank.txt";

        final List<LocationEnum> fileContents = classUnderTest.retrieveFile(fileName);

        Assertions.assertArrayEquals(fileContents.toArray(), expectedReturn.toArray());
    }

    @Test
    public void testReadingFileWithSeveralLinesReturnsTheirContents() {
        final List<LocationEnum> expectedReturn = List.of(
                LocationEnum.R, LocationEnum.O, LocationEnum.Y,
                LocationEnum.G, LocationEnum.B, LocationEnum.V
        );
        final String fileName = "src/test/resources/test-file-one.txt";

        final List<LocationEnum> fileContents = classUnderTest.retrieveFile(fileName);

        Assertions.assertArrayEquals(fileContents.toArray(), expectedReturn.toArray());
    }

}
