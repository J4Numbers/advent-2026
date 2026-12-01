package uk.j4numbers.adventofcode.day2.utils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FileIO {
    private final Logger logger = LoggerFactory.getLogger(FileIO.class);

    public boolean testFileExists(final String fileName) {
        final File fileToCheck = new File(fileName);
        return fileToCheck.exists() && fileToCheck.isFile();
    }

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
