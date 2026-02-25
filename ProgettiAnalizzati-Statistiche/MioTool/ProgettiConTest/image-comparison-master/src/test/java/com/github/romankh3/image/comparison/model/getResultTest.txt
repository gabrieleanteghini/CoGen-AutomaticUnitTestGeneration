package com.github.romankh3.image.comparison.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getResultTest {

    @Test
    public void testGetResult() {
        // Create test data
        BufferedImage expectedImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        BufferedImage actualImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        BufferedImage resultImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        
        // Create ImageComparisonResult instance
        ImageComparisonResult result = new ImageComparisonResult()
                .setExpected(expectedImage)
                .setActual(actualImage)
                .setResult(resultImage);

        // Test the getResult method
        BufferedImage resultValue = result.getResult();
        
        // Verify the result
        assertSame(resultImage, resultValue, "The getResult method should return the result image");
    }
}
