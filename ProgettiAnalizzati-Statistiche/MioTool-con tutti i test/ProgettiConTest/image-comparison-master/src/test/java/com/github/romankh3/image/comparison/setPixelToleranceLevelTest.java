package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setPixelToleranceLevelTest {

    private ImageComparison imageComparison;

    @BeforeEach
    public void setUp() {
        imageComparison = new ImageComparison();
    }

    @Test
    public void testSetPixelToleranceLevelWithinRange() {
        double expectedPixelToleranceLevel = 0.5;

        ImageComparison result = imageComparison.setPixelToleranceLevel(expectedPixelToleranceLevel);

        assertEquals(expectedPixelToleranceLevel, result.getPixelToleranceLevel());
        assertEquals(expectedPixelToleranceLevel * 10, result.getDifferenceConstant());
    }

    @Test
    public void testSetPixelToleranceLevelAboveRange() {
        double expectedPixelToleranceLevel = 1.5;

        ImageComparison result = imageComparison.setPixelToleranceLevel(expectedPixelToleranceLevel);

        assertEquals(0.0, result.getPixelToleranceLevel());
        assertEquals(0.0, result.getDifferenceConstant());
    }

    @Test
    public void testSetPixelToleranceLevelBelowRange() {
        double expectedPixelToleranceLevel = -0.5;

        ImageComparison result = imageComparison.setPixelToleranceLevel(expectedPixelToleranceLevel);

        assertEquals(0.0, result.getPixelToleranceLevel());
        assertEquals(0.0, result.getDifferenceConstant());
    }

    @Test
    public void testSetPixelToleranceLevelExactLowerBound() {
        double expectedPixelToleranceLevel = 0.0;

        ImageComparison result = imageComparison.setPixelToleranceLevel(expectedPixelToleranceLevel);

        assertEquals(expectedPixelToleranceLevel, result.getPixelToleranceLevel());
        assertEquals(expectedPixelToleranceLevel * 10, result.getDifferenceConstant());
    }

    @Test
    public void testSetPixelToleranceLevelExactUpperBound() {
        double expectedPixelToleranceLevel = 0.9999999999;

        ImageComparison result = imageComparison.setPixelToleranceLevel(expectedPixelToleranceLevel);

        assertEquals(expectedPixelToleranceLevel, result.getPixelToleranceLevel());
        assertEquals(expectedPixelToleranceLevel * 10, result.getDifferenceConstant());
    }

    @Test
    public void testSetPixelToleranceLevelAboveUpperBound() {
        double expectedPixelToleranceLevel = 2.0;

        ImageComparison result = imageComparison.setPixelToleranceLevel(expectedPixelToleranceLevel);

        assertEquals(0.0, result.getPixelToleranceLevel());
        assertEquals(0.0, result.getDifferenceConstant());
    }

    @Test
    public void testSetPixelToleranceLevelBelowLowerBound() {
        double expectedPixelToleranceLevel = -1.0;

        ImageComparison result = imageComparison.setPixelToleranceLevel(expectedPixelToleranceLevel);

        assertEquals(0.0, result.getPixelToleranceLevel());
        assertEquals(0.0, result.getDifferenceConstant());
    }
}
