package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class isAllowedPercentOfDifferentPixelsTest {

    private ImageComparison imageComparison;

    @BeforeEach
    public void setUp() {
        imageComparison = new ImageComparison(null, null, null);
    }

    @Test
    public void testIsAllowedPercentOfDifferentPixels_WhenCountIsEqualToTotalPixels() {
        long countOfDifferentPixels = 100; 
        boolean result = imageComparison.isAllowedPercentOfDifferentPixels(countOfDifferentPixels);
        assertTrue(result);
    }

    @Test
    public void testIsAllowedPercentOfDifferentPixels_WhenCountIsZero() {
        long countOfDifferentPixels = 0; 
        boolean result = imageComparison.isAllowedPercentOfDifferentPixels(countOfDifferentPixels);
        assertTrue(result);
    }

    @Test
    public void testIsAllowedPercentOfDifferentPixels_WhenCountExceedsTotalPixels() {
        long countOfDifferentPixels = 200; 
        boolean result = imageComparison.isAllowedPercentOfDifferentPixels(countOfDifferentPixels);
        assertFalse(result);
    }

    @Test
    public void testIsAllowedPercentOfDifferentPixels_WhenCountIsLessThanZero() {
        long countOfDifferentPixels = -1; 
        boolean result = imageComparison.isAllowedPercentOfDifferentPixels(countOfDifferentPixels);
        assertFalse(result);
    }

    @Test
    public void testIsAllowedPercentOfDifferentPixels_WhenCountIsGreaterThanZeroAndExceedsAllowedPercent() {
        long countOfDifferentPixels = 150; 
        boolean result = imageComparison.isAllowedPercentOfDifferentPixels(countOfDifferentPixels);
        assertFalse(result);
    }

    @Test
    public void testIsAllowedPercentOfDifferentPixels_WhenCountIsGreaterThanZeroAndEqualToAllowedPercent() {
        long countOfDifferentPixels = 100; 
        boolean result = imageComparison.isAllowedPercentOfDifferentPixels(countOfDifferentPixels);
        assertTrue(result);
    }

    @Test
    public void testIsAllowedPercentOfDifferentPixels_WhenCountIsGreaterThanZeroAndLessThanAllowedPercent() {
        long countOfDifferentPixels = 50; 
        boolean result = imageComparison.isAllowedPercentOfDifferentPixels(countOfDifferentPixels);
        assertTrue(result);
    }
}
