package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

public class isFillExcludedRectanglesTest {

    private ImageComparison imageComparison;

    @BeforeEach
    public void setUp() {
        imageComparison = new ImageComparison();
    }

    @Test
    public void testIsFillExcludedRectangles() {
        boolean fillExcludedRectangles = imageComparison.isFillExcludedRectangles();
        assertFalse(fillExcludedRectangles);
    }

    @Test
    public void testIsFillExcludedRectanglesWhenTrue() {
        imageComparison.setFillExcludedRectangles(true);
        boolean fillExcludedRectangles = imageComparison.isFillExcludedRectangles();
        assertTrue(fillExcludedRectangles);
    }

    @Test
    public void testIsFillExcludedRectanglesWhenFalse() {
        imageComparison.setFillExcludedRectangles(false);
        boolean fillExcludedRectangles = imageComparison.isFillExcludedRectangles();
        assertFalse(fillExcludedRectangles);
    }
}
