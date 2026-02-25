package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class isFillDifferenceRectanglesTest {

    private ImageComparison imageComparison;

    @BeforeEach
    public void setup() {
        imageComparison = new ImageComparison();
    }

    @Test
    public void testIsFillDifferenceRectangles() {
        // given
        // when
        boolean result = imageComparison.isFillDifferenceRectangles();
        // then
        assertFalse(result);
    }

    @Test
    public void testIsFillDifferenceRectanglesReturnsTrueWhenSet() {
        // given
        imageComparison.setFillDifferenceRectangles(true);
        // when
        boolean result = imageComparison.isFillDifferenceRectangles();
        // then
        assertTrue(result);
    }

    @Test
    public void testIsFillDifferenceRectanglesReturnsFalseWhenNotSet() {
        // given
        imageComparison.setFillDifferenceRectangles(false);
        // when
        boolean result = imageComparison.isFillDifferenceRectangles();
        // then
        assertFalse(result);
    }
}
