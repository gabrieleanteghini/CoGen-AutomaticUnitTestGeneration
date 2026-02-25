package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class getPercentOpacityExcludedRectanglesTest {

    private ImageComparison imageComparison;

    @BeforeEach
    public void setUp() {
        ImageComparison imageComparison = new ImageComparison(null, null, null);
    }

    @AfterEach
    public void tearDown() {
        imageComparison = null;
    }

    @Test
    public void testGetPercentOpacityExcludedRectangles() {
        double expected = 0.0;
        double actual = imageComparison.getPercentOpacityExcludedRectangles();
        assertEquals(expected, actual);
    }

    @Test
    public void testGetPercentOpacityExcludedRectanglesWithPositiveValue() {
        double expected = 0.5;
        imageComparison.setPercentOpacityExcludedRectangles(0.5);
        double actual = imageComparison.getPercentOpacityExcludedRectangles();
        assertEquals(expected, actual);
    }

    @Test
    public void testGetPercentOpacityExcludedRectanglesWithNegativeValue() {
        double expected = -0.5;
        imageComparison.setPercentOpacityExcludedRectangles(-0.5);
        double actual = imageComparison.getPercentOpacityExcludedRectangles();
        assertEquals(expected, actual);
    }

    @Test
    public void testGetPercentOpacityExcludedRectanglesWithMaximumValue() {
        double expected = Double.MAX_VALUE;
        imageComparison.setPercentOpacityExcludedRectangles(Double.MAX_VALUE);
        double actual = imageComparison.getPercentOpacityExcludedRectangles();
        assertEquals(expected, actual);
    }

    @Test
    public void testGetPercentOpacityExcludedRectanglesWithMinimumValue() {
        double expected = Double.MIN_VALUE;
        imageComparison.setPercentOpacityExcludedRectangles(Double.MIN_VALUE);
        double actual = imageComparison.getPercentOpacityExcludedRectangles();
        assertEquals(expected, actual);
    }

    @Test
    public void testGetPercentOpacityExcludedRectanglesAfterModification() {
        double expected = 0.25;
        imageComparison.setPercentOpacityExcludedRectangles(0.5);
        imageComparison.setPercentOpacityExcludedRectangles(0.25);
        double actual = imageComparison.getPercentOpacityExcludedRectangles();
        assertEquals(expected, actual);
    }
}
