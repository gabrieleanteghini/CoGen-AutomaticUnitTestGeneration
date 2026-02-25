package com.github.romankh3.image.comparison.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.awt.Point;

public class setResultTest {

    @Test
    public void testSetResult() {
        // Create test objects
        BufferedImage expected = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        BufferedImage actual = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        BufferedImage result = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        ImageComparisonResult imageComparisonResult = new ImageComparisonResult();

        // Call the method to be tested
        ImageComparisonResult updatedResult = imageComparisonResult.setResult(result);

        // Assert the updated result
        assertSame(result, updatedResult.getResult());
    }
}
