package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setDifferenceRectangleFillingTest {

    @Test
    public void testSetDifferenceRectangleFilling() {
        ImageComparison imageComparison = new ImageComparison(null, null, null);

        // Test case 1
        boolean fillRectangles1 = true;
        double percentOpacity1 = 0.5;
        ImageComparison result1 = imageComparison.setDifferenceRectangleFilling(fillRectangles1, percentOpacity1);
        assertNotNull(result1);
        assertEquals(fillRectangles1, result1.fillRectangles);
        assertEquals(percentOpacity1, result1.percentOpacityDifferenceRectangles);

        // Test case 2
        boolean fillRectangles2 = false;
        double percentOpacity2 = 0.75;
        ImageComparison result2 = imageComparison.setDifferenceRectangleFilling(fillRectangles2, percentOpacity2);
        assertNotNull(result2);
        assertEquals(fillRectangles2, result2.fillRectangles);
        assertEquals(percentOpacity2, result2.percentOpacityDifferenceRectangles);
    }

    @Test
    public void testSetDifferenceRectangleFillingWithZeroOpacity() {
        ImageComparison imageComparison = new ImageComparison();

        // Test case 1
        boolean fillRectangles = true;
        double percentOpacity = 0.0;
        ImageComparison result = imageComparison.setDifferenceRectangleFilling(fillRectangles, percentOpacity);
        assertNotNull(result);
        assertEquals(fillRectangles, result.fillRectangles);
        assertEquals(percentOpacity, result.percentOpacityDifferenceRectangles);
    }

    @Test
    public void testSetDifferenceRectangleFillingWithNegativeOpacity() {
        ImageComparison imageComparison = new ImageComparison();

        // Test case 2
        boolean fillRectangles = true;
        double percentOpacity = -0.5;
        ImageComparison result = imageComparison.setDifferenceRectangleFilling(fillRectangles, percentOpacity);
        assertNotNull(result);
        assertEquals(fillRectangles, result.fillRectangles);
        assertEquals(percentOpacity, result.percentOpacityDifferenceRectangles);
    }
}
