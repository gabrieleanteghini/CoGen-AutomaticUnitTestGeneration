package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class setAllowingPercentOfDifferentPixelsTest {

    private ImageComparison imageComparison;

    @BeforeEach
    public void setUp() {
        imageComparison = new ImageComparison();
    }

    @Test
    public void testSetAllowingPercentOfDifferentPixels_withValidInput() {
        double input = 80.0;
        ImageComparison result = imageComparison.setAllowingPercentOfDifferentPixels(input);
        assertEquals(input, result.getAllowingPercentOfDifferentPixels());
    }

    @Test
    public void testSetAllowingPercentOfDifferentPixels_withLowerBoundary() {
        double input = 0.0;
        ImageComparison result = imageComparison.setAllowingPercentOfDifferentPixels(input);
        assertEquals(input, result.getAllowingPercentOfDifferentPixels());
    }

    @Test
    public void testSetAllowingPercentOfDifferentPixels_withUpperBoundary() {
        double input = 100.0;
        ImageComparison result = imageComparison.setAllowingPercentOfDifferentPixels(input);
        assertEquals(input, result.getAllowingPercentOfDifferentPixels());
    }

    @Test
    public void testSetAllowingPercentOfDifferentPixels_withNegativeInput() {
        double input = -50.0;
        ImageComparison result = imageComparison.setAllowingPercentOfDifferentPixels(input);
        assertEquals(0.0, result.getAllowingPercentOfDifferentPixels());
    }

    @Test
    public void testSetAllowingPercentOfDifferentPixels_withBeyondUpperBoundaryInput() {
        double input = 150.0;
        ImageComparison result = imageComparison.setAllowingPercentOfDifferentPixels(input);
        assertEquals(100.0, result.getAllowingPercentOfDifferentPixels());
    }
}
