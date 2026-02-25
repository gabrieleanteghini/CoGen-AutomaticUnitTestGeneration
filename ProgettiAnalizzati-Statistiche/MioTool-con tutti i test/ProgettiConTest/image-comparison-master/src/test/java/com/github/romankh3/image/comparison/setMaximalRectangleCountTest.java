package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setMaximalRectangleCountTest {

    @Test
    public void testSetMaximalRectangleCount() {
        // Create an instance of ImageComparison
        ImageComparison imageComparison = new ImageComparison();
        
        // Set maximal rectangle count to a certain value
        Integer maximalRectangleCount = 5;
        ImageComparison result = imageComparison.setMaximalRectangleCount(maximalRectangleCount);

        // Verify that the maximal rectangle count is set correctly
        assertEquals(maximalRectangleCount, result.maximalRectangleCount);
        
        // Verify that the method returns the instance of ImageComparison correctly
        assertSame(imageComparison, result);
    }
}
