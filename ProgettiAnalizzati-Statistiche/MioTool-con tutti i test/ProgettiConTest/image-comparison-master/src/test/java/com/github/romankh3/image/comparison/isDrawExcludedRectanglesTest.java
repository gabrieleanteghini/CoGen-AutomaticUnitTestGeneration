package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class isDrawExcludedRectanglesTest {

    @Test
    public void testIsDrawExcludedRectangles() {
        ImageComparison imageComparison = new ImageComparison(null, null, null);
        boolean result = imageComparison.isDrawExcludedRectangles();
        assertEquals(false, result);
    }

    @Test
    public void testIsDrawExcludedRectanglesTrue() {
        ImageComparison imageComparison = new ImageComparison(null, null, null);
        imageComparison.setDrawExcludedRectangles(true);
        boolean result = imageComparison.isDrawExcludedRectangles();
        assertEquals(true, result);
    }

    @Test
    public void testIsDrawExcludedRectanglesFalse() {
        ImageComparison imageComparison = new ImageComparison(null, null, null);
        imageComparison.setDrawExcludedRectangles(false);
        boolean result = imageComparison.isDrawExcludedRectangles();
        assertEquals(false, result);
    }
}
