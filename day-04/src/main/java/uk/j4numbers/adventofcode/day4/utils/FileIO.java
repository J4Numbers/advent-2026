package uk.j4numbers.adventofcode.day4.utils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Worker class to load in the puzzle input and convert it into whatever is
 * necessary for the rest of the application.
 */
public class FileIO {
    /**
     * Simple logger
     */
    private final Logger logger = LoggerFactory.getLogger(FileIO.class);

    /**
     * Test whether a provided file exists
     *
     * @param fileName The file to test existence of
     * @return True if the provided file exists as a file
     */
    public boolean testFileExists(final String fileName) {
        final File fileToCheck = new File(fileName);
        return fileToCheck.exists() && fileToCheck.isFile();
    }

    /**
     * Retrieve a given file from the file system after converting it into a series
     * of instructions which act as our puzzle input.
     *
     * @param pathToFile The file to read
     * @return A series of instructions for the puzzle input
     */
    public List<String> retrieveFile(final String pathToFile) {
        final List<String> fileContents = new ArrayList<>();
        if (testFileExists(pathToFile)) {
            try (Reader fileInput = new BufferedReader(new FileReader(pathToFile))) {
                fileContents.addAll(fileInput.readAllLines());
            } catch (IOException ioe) {
                logger.error("Unable to read file...", ioe);
            }
        } else {
            logger.warn("File at location {} did not exist", pathToFile);
        }

        return fileContents;
    }
}
