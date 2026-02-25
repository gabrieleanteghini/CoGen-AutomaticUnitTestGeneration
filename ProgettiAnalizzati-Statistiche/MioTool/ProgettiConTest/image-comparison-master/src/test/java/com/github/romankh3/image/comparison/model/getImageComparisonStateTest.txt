package com.github.romankh3.image.comparison.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getImageComparisonStateTest {

    @Test
    void testGetImageComparisonState() {
        // Create test data
        BufferedImage expected = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        BufferedImage actual = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        ImageComparisonResult result = ImageComparisonResult.defaultMatchResult(expected, actual);

        // Test the method
        ImageComparisonState state = result.getImageComparisonState();

        // Check the result
        assertNotNull(state);
        assertEquals(ImageComparisonState.MATCH, state);
    }
}
