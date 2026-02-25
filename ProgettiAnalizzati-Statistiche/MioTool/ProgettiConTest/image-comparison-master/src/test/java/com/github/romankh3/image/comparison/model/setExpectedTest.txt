package com.github.romankh3.image.comparison.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setExpectedTest {

    @Test
    public void testSetExpected() {
        // Create a new instance of ImageComparisonResult
        ImageComparisonResult result = new ImageComparisonResult();

        // Create a BufferedImage object
        BufferedImage expected = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);

        // Set the expected BufferedImage object using setExpected method
        ImageComparisonResult updatedResult = result.setExpected(expected);

        // Verify that the expected BufferedImage object is set correctly
        assertEquals(expected, updatedResult.getExpected());
    }
}
