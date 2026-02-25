package com.github.romankh3.image.comparison.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getDifferencePercentTest {

    @Test
    public void testGetDifferencePercent() {
        // Create sample images
        BufferedImage expected = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        BufferedImage actual = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        
        // Create ImageComparisonResult object
        ImageComparisonResult result = new ImageComparisonResult()
                .setExpected(expected)
                .setActual(actual)
                .setDifferencePercent(15);
        
        // Perform the test
        float differencePercent = result.getDifferencePercent();
        
        // Assert the result
        assertEquals(15, differencePercent);
    }

}
