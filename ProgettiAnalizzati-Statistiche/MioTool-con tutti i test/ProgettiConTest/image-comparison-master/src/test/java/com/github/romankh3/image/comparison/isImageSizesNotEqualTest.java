package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.image.BufferedImage;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class isImageSizesNotEqualTest {

    private ImageComparison imageComparison;
    private BufferedImage expected;
    private BufferedImage actual;

    @BeforeEach
    void setUp() {
        imageComparison = new ImageComparison();
        expected = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        actual = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
    }

    @Test
    @DisplayName("Should return false when image sizes are equal")
    void testIsImageSizesNotEqual_EqualSizes() {
        boolean result = imageComparison.isImageSizesNotEqual(expected, actual);
        assertFalse(result);
    }

    @Test
    @DisplayName("Should return true when image heights are not equal")
    void testIsImageSizesNotEqual_HeightNotEqual() {
        expected = new BufferedImage(10, 11, BufferedImage.TYPE_INT_RGB);
        boolean result = imageComparison.isImageSizesNotEqual(expected, actual);
        assertTrue(result);
    }

    @Test
    @DisplayName("Should return true when image widths are not equal")
    void testIsImageSizesNotEqual_WidthNotEqual() {
        expected = new BufferedImage(11, 10, BufferedImage.TYPE_INT_RGB);
        boolean result = imageComparison.isImageSizesNotEqual(expected, actual);
        assertTrue(result);
    }

    @Test
    @DisplayName("Should return true when both image heights and widths are not equal")
    void testIsImageSizesNotEqual_HeightAndWidthNotEqual() {
        expected = new BufferedImage(11, 11, BufferedImage.TYPE_INT_RGB);
        boolean result = imageComparison.isImageSizesNotEqual(expected, actual);
        assertTrue(result);
    }

    @Test
    @DisplayName("Should return true when expected image is null")
    void testIsImageSizesNotEqual_ExpectedNull() {
        expected = null;
        boolean result = imageComparison.isImageSizesNotEqual(expected, actual);
        assertTrue(result);
    }

    @Test
    @DisplayName("Should return true when actual image is null")
    void testIsImageSizesNotEqual_ActualNull() {
        actual = null;
        boolean result = imageComparison.isImageSizesNotEqual(expected, actual);
        assertTrue(result);
    }

    @Test
    @DisplayName("Should return true when both expected and actual images are null")
    void testIsImageSizesNotEqual_BothNull() {
        expected = null;
        actual = null;
        boolean result = imageComparison.isImageSizesNotEqual(expected, actual);
        assertTrue(result);
    }

    @Test
    @DisplayName("Should return true when expected image height is 0 and actual image height is not 0")
    void testIsImageSizesNotEqual_ExpectedHeightZero() {
        expected = new BufferedImage(10, 0, BufferedImage.TYPE_INT_RGB);
        boolean result = imageComparison.isImageSizesNotEqual(expected, actual);
        assertTrue(result);
    }

    @Test
    @DisplayName("Should return true when actual image height is 0 and expected image height is not 0")
    void testIsImageSizesNotEqual_ActualHeightZero() {
        actual = new BufferedImage(10, 0, BufferedImage.TYPE_INT_RGB);
        boolean result = imageComparison.isImageSizesNotEqual(expected, actual);
        assertTrue(result);
    }

    @Test
    @DisplayName("Should return true when both expected and actual image heights are 0")
    void testIsImageSizesNotEqual_BothHeightsZero() {
        expected = new BufferedImage(10, 0, BufferedImage.TYPE_INT_RGB);
        actual = new BufferedImage(10, 0, BufferedImage.TYPE_INT_RGB);
        boolean result = imageComparison.isImageSizesNotEqual(expected, actual);
        assertTrue(result);
    }

    @Test
    @DisplayName("Should return true when expected image width is 0 and actual image width is not 0")
    void testIsImageSizesNotEqual_ExpectedWidthZero() {
        expected = new BufferedImage(0, 10, BufferedImage.TYPE_INT_RGB);
        boolean result = imageComparison.isImageSizesNotEqual(expected, actual);
        assertTrue(result);
    }

    @Test
    @DisplayName("Should return true when actual image width is 0 and expected image width is not 0")
    void testIsImageSizesNotEqual_ActualWidthZero() {
        actual = new BufferedImage(0, 10, BufferedImage.TYPE_INT_RGB);
        boolean result = imageComparison.isImageSizesNotEqual(expected, actual);
        assertTrue(result);
    }

    @Test
    @DisplayName("Should return true when both expected and actual image widths are 0")
    void testIsImageSizesNotEqual_BothWidthsZero() {
        expected = new BufferedImage(0, 10, BufferedImage.TYPE_INT_RGB);
        actual = new BufferedImage(0, 10, BufferedImage.TYPE_INT_RGB);
        boolean result = imageComparison.isImageSizesNotEqual(expected, actual);
        assertTrue(result);
    }
}
