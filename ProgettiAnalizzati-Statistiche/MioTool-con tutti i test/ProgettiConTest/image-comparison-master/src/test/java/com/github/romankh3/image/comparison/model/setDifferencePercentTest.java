package com.github.romankh3.image.comparison.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.awt.image.BufferedImage;

public class setDifferencePercentTest {

    @Test
    public void testSetDifferencePercent() {
        // Set up test data
        BufferedImage expected = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        BufferedImage actual = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        float expectedDifferencePercent = 0.5f;
        ImageComparisonResult result = new ImageComparisonResult();

        // Call the method
        ImageComparisonResult updatedResult = result.setDifferencePercent(expectedDifferencePercent);

        // Assert the result
        assertEquals(expectedDifferencePercent, updatedResult.getDifferencePercent(), 0.001);
        assertSame(result, updatedResult);
    }

    @Test
    public void testSetDifferencePercentWithNegativeValue() {
        // Set up test data
        BufferedImage expected = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        BufferedImage actual = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        float expectedDifferencePercent = -0.5f;
        ImageComparisonResult result = new ImageComparisonResult();

        // Call the method
        ImageComparisonResult updatedResult = result.setDifferencePercent(expectedDifferencePercent);

        // Assert the result
        assertEquals(expectedDifferencePercent, updatedResult.getDifferencePercent(), 0.001);
        assertSame(result, updatedResult);
    }

    @Test
    public void testSetDifferencePercentWithZeroValue() {
        // Set up test data
        BufferedImage expected = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        BufferedImage actual = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        float expectedDifferencePercent = 0.0f;
        ImageComparisonResult result = new ImageComparisonResult();

        // Call the method
        ImageComparisonResult updatedResult = result.setDifferencePercent(expectedDifferencePercent);

        // Assert the result
        assertEquals(expectedDifferencePercent, updatedResult.getDifferencePercent(), 0.001);
        assertSame(result, updatedResult);
    }

    @Test
    public void testSetDifferencePercent2() {
        // Set up test data
        BufferedImage expected = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        BufferedImage actual = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        float expectedDifferencePercent = 0.5f;
        ImageComparisonResult result = new ImageComparisonResult();

        // Call the method
        ImageComparisonResult updatedResult = result.setDifferencePercent(expectedDifferencePercent);

        // Assert the result
        assertEquals(expectedDifferencePercent, updatedResult.getDifferencePercent(), 0.001);
        assertSame(result, updatedResult);
    }
}
