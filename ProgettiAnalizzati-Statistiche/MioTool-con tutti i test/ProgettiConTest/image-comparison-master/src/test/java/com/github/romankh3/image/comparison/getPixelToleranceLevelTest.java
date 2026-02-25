package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getPixelToleranceLevelTest {

    private ImageComparison imageComparison;

    @BeforeEach
    public void setUp() {
        imageComparison = new ImageComparison(null, null, null);
    }

    @Test
    public void testGetPixelToleranceLevel() {
        // Test with positive tolerance level
        double expected1 = 0.1;
        double actual1 = imageComparison.getPixelToleranceLevel();
        assertEquals(expected1, actual1);

        // Test with zero tolerance level
        double expected2 = 0.0;
        double actual2 = imageComparison.getPixelToleranceLevel();
        assertEquals(expected2, actual2);

        // Test with negative tolerance level
        double expected3 = -0.1;
        double actual3 = imageComparison.getPixelToleranceLevel();
        assertEquals(expected3, actual3);
    }

    @Test
    public void testGetPixelToleranceLevelWithLargeTolerance() {
        // Test with large positive tolerance level
        double expected = 100.0;
        imageComparison.setPixelToleranceLevel(expected);
        double actual = imageComparison.getPixelToleranceLevel();
        assertEquals(expected, actual);
    }

    @Test
    public void testGetPixelToleranceLevelWithDecimalTolerance() {
        // Test with decimal tolerance level
        double expected = 0.05;
        imageComparison.setPixelToleranceLevel(expected);
        double actual = imageComparison.getPixelToleranceLevel();
        assertEquals(expected, actual);
    }

    @Test
    public void testGetPixelToleranceLevelWithNegativeLargeTolerance() {
        // Test with negative large tolerance level
        double expected = -100.0;
        imageComparison.setPixelToleranceLevel(expected);
        double actual = imageComparison.getPixelToleranceLevel();
        assertEquals(expected, actual);
    }
}
