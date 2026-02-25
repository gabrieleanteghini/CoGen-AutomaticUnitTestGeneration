package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

public class populateTheMatrixOfTheDifferencesTest {

    private ImageComparison imageComparison;

    @BeforeEach
    public void setUp() {
        imageComparison = new ImageComparison();
        // Create and set the expected and actual images
        // Populate the excluded areas if needed
    }

    @Test
    public void testPopulateTheMatrixOfTheDifferences_NoDifferences() {
        // Create a scenario where there are no differences between the expected and actual images
        long countOfDifferentPixels = imageComparison.populateTheMatrixOfTheDifferences();
        assertEquals(0, countOfDifferentPixels);
        // Additional assertions or verifications if needed
    }

    @Test
    public void testPopulateTheMatrixOfTheDifferences_DifferencesExist() {
        // Create a scenario where there are differences between the expected and actual images
        // Populate the expected differences count and the matrix of differences
        long expectedCountOfDifferentPixels = ?; // Fill in the expected count of different pixels
        long countOfDifferentPixels = imageComparison.populateTheMatrixOfTheDifferences();
        assertEquals(expectedCountOfDifferentPixels, countOfDifferentPixels);
        // Additional assertions or verifications if needed
    }
    
    @Test
    public void testPopulateTheMatrixOfTheDifferences_WithExcludedAreas() {
        // Create a scenario where there are differences between the expected and actual images,
        // but some areas are excluded
        // Populate the expected differences count, the matrix of differences, and the excluded areas

        // Set up the excluded areas
        List<Point> excludedAreas = new ArrayList<>();
        excludedAreas.add(new Point(0, 0));
        excludedAreas.add(new Point(1, 1));
        imageComparison.setExcludedAreas(excludedAreas);

        // Populate the expected differences count and the matrix of differences
        long expectedCountOfDifferentPixels = ?; // Fill in the expected count of different pixels
        long countOfDifferentPixels = imageComparison.populateTheMatrixOfTheDifferences();
        assertEquals(expectedCountOfDifferentPixels, countOfDifferentPixels);
        // Additional assertions or verifications if needed
    }
}
