package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setDrawExcludedRectanglesTest {

    @Test
    public void testSetDrawExcludedRectangles() {
        ImageComparison imageComparison = new ImageComparison(null, null, null);
        
        // Test case 1: Set drawExcludedRectangles to true
        boolean drawExcludedRectangles = true;
        ImageComparison result1 = imageComparison.setDrawExcludedRectangles(drawExcludedRectangles);
        assertEquals(drawExcludedRectangles, result1.isDrawExcludedRectangles());
        
        // Test case 2: Set drawExcludedRectangles to false
        drawExcludedRectangles = false;
        ImageComparison result2 = imageComparison.setDrawExcludedRectangles(drawExcludedRectangles);
        assertEquals(drawExcludedRectangles, result2.isDrawExcludedRectangles());
    }
}
