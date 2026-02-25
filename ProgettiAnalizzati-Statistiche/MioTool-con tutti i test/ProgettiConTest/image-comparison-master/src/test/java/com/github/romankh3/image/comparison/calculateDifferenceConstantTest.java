package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class calculateDifferenceConstantTest {

    private ImageComparison imageComparison;

    @BeforeEach
    public void setUp() {
        imageComparison = new ImageComparison(null, null);
    }

    @Test
    public void testCalculateDifferenceConstant() {
        double result = imageComparison.calculateDifferenceConstant();
        assertEquals(0, result);
    }

    @Test
    public void testCalculateDifferenceConstantWithPixelToleranceZero() {
        imageComparison.setPixelToleranceLevel(0);
        double result = imageComparison.calculateDifferenceConstant();
        assertEquals(0, result);
    }

    @Test
    public void testCalculateDifferenceConstantWithPixelToleranceMax() {
        imageComparison.setPixelToleranceLevel(Double.MAX_VALUE);
        double result = imageComparison.calculateDifferenceConstant();
        assertEquals(Double.POSITIVE_INFINITY, result);
    }

    @Test
    public void testCalculateDifferenceConstantWithNegativePixelTolerance() {
        imageComparison.setPixelToleranceLevel(-10);
        double result = imageComparison.calculateDifferenceConstant();
        assertEquals(0, result);
    }
}
