package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getAllowingPercentOfDifferentPixelsTest {

    @Test
    public void testGetAllowingPercentOfDifferentPixels() {
        ImageComparison imageComparison = new ImageComparison(null, null, null);
        
        double result = imageComparison.getAllowingPercentOfDifferentPixels();
        
        // Add assertions here
    }

    @Test
    public void testGetAllowingPercentOfDifferentPixelsReturnsZero() {
        ImageComparison imageComparison = new ImageComparison(null, null, null);
        
        double result = imageComparison.getAllowingPercentOfDifferentPixels();
        
        assertEquals(0.0, result, "Expected 0.0 when no pixels are different");
    }

    @Test
    public void testGetAllowingPercentOfDifferentPixelsReturnsOneHundred() {
        ImageComparison imageComparison = new ImageComparison(null, null, null);
        
        // Simulate a scenario where all pixels are different
        imageComparison.setAllowingPercentOfDifferentPixels(100.0);
        
        double result = imageComparison.getAllowingPercentOfDifferentPixels();
        
        assertEquals(100.0, result, "Expected 100.0 when all pixels are different");
    }

    @Test
    public void testGetAllowingPercentOfDifferentPixelsReturnsValidValue() {
        ImageComparison imageComparison = new ImageComparison(null, null, null);
        
        // Set a custom allowing percent of different pixels
        double expected = 50.0;
        imageComparison.setAllowingPercentOfDifferentPixels(expected);
        
        double result = imageComparison.getAllowingPercentOfDifferentPixels();
        
        assertEquals(expected, result, "Expected " + expected + " when allowing percent is set");
    }
}
