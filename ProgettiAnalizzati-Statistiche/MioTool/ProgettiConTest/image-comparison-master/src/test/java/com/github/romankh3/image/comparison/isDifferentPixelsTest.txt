package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class isDifferentPixelsTest {

    private ImageComparison imageComparison;

    @BeforeEach
    public void setUp() {
        imageComparison = new ImageComparison();
    }

    @Test
    public void testIsDifferentPixels_sameRgb_returnsFalse() {
        int expectedRgb = 0xFF0000; // red
        int actualRgb = 0xFF0000; // red

        boolean result = imageComparison.isDifferentPixels(expectedRgb, actualRgb);

        assertFalse(result);
    }

    @Test
    public void testIsDifferentPixels_differentRgbWithZeroTolerance_returnsTrue() {
        int expectedRgb = 0xFF0000; // red
        int actualRgb = 0x00FF00; // green
        imageComparison.pixelToleranceLevel = 0.0;

        boolean result = imageComparison.isDifferentPixels(expectedRgb, actualRgb);

        assertTrue(result);
    }

    @Test
    public void testIsDifferentPixels_differentRgbWithNonZeroTolerance_returnsTrue() {
        int expectedRgb = 0xFF0000; // red
        int actualRgb = 0x00FF00; // green
        imageComparison.pixelToleranceLevel = 100.0;

        boolean result = imageComparison.isDifferentPixels(expectedRgb, actualRgb);

        assertTrue(result);
    }

    @Test
    public void testIsDifferentPixels_differentRgbWithToleranceInRange_returnsTrue() {
        int expectedRgb = 0xFF0000; // red
        int actualRgb = 0xFF5050; // light red
        imageComparison.pixelToleranceLevel = 75.0;

        boolean result = imageComparison.isDifferentPixels(expectedRgb, actualRgb);

        assertTrue(result);
    }

    @Test
    public void testIsDifferentPixels_differentRgbWithToleranceOutsideRange_returnsFalse() {
        int expectedRgb = 0xFF0000; // red
        int actualRgb = 0xFF5050; // light red
        imageComparison.pixelToleranceLevel = 70.0;

        boolean result = imageComparison.isDifferentPixels(expectedRgb, actualRgb);

        assertFalse(result);
    }

    @Test
    public void testIsDifferentPixels_differentRgbWithNegativeTolerance_throwsException() {
        int expectedRgb = 0xFF0000; // red
        int actualRgb = 0xFF5050; // light red
        imageComparison.pixelToleranceLevel = -10.0;

        assertThrows(IllegalArgumentException.class, () -> {
            imageComparison.isDifferentPixels(expectedRgb, actualRgb);
        });
    }
}
