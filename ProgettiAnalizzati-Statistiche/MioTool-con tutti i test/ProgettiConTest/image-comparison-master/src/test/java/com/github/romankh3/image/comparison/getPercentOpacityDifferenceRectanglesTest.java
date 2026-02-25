package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getPercentOpacityDifferenceRectanglesTest {

    @Test
    public void testGetPercentOpacityDifferenceRectangles() {
        ImageComparison imageComparison = new ImageComparison(null, null, null);
        double result = imageComparison.getPercentOpacityDifferenceRectangles();
        assertEquals(0.0, result);
    }

    @Test
    public void testGetPercentOpacityDifferenceRectanglesWithNonZeroDifference() {
        ImageComparison imageComparison = new ImageComparison(null, null, null);
        imageComparison.setPercentOpacityDifferenceRectangles(0.5);
        double result = imageComparison.getPercentOpacityDifferenceRectangles();
        assertEquals(0.5, result);
    }

    @Test
    public void testGetPercentOpacityDifferenceRectanglesWithNegativeDifference() {
        ImageComparison imageComparison = new ImageComparison(null, null, null);
        imageComparison.setPercentOpacityDifferenceRectangles(-0.2);
        double result = imageComparison.getPercentOpacityDifferenceRectangles();
        assertEquals(-0.2, result);
    }

    @Test
    public void testGetPercentOpacityDifferenceRectanglesWithDefaultDifference() {
        ImageComparison imageComparison = new ImageComparison(null, null, null);
        double result = imageComparison.getPercentOpacityDifferenceRectangles();
        assertEquals(0.0, result);
    }

}
