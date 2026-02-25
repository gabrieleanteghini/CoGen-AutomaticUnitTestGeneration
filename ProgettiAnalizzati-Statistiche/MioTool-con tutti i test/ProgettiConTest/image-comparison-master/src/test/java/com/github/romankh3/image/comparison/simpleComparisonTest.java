package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

import com.github.romankh3.image.comparison.model.ImageComparisonResult;

import java.awt.image.BufferedImage;

public class simpleComparisonTest {

    @Test
    public void testSimpleComparisonSameSize() {
        // Arrange
        BufferedImage expected = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        BufferedImage actual = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        ImageComparison imageComparison = new ImageComparison(expected, actual);

        // Act
        ImageComparisonResult result = imageComparison.simpleComparison();

        // Assert
        assertEquals(0, result.getDifferencePercent(), "Difference should be 0%");
        assertTrue(result.isMatch(), "Images should match");
    }

    @Test
    public void testSimpleComparisonDifferentSize() {
        // Arrange
        BufferedImage expected = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        BufferedImage actual = new BufferedImage(200, 200, BufferedImage.TYPE_INT_RGB);
        ImageComparison imageComparison = new ImageComparison(expected, actual);

        // Act
        ImageComparisonResult result = imageComparison.simpleComparison();

        // Assert
        assertTrue(result.isSizeMismatch(), "Images should have different sizes");
        assertFalse(result.isMatch(), "Images should not match");
        assertEquals(expected.getWidth(), result.getActual().getWidth(), "Actual image should be resized to expected image's width");
        assertEquals(expected.getHeight(), result.getActual().getHeight(), "Actual image should be resized to expected image's height");
    }

    @Test
    public void testSimpleComparisonFirstDifferences() {
        // Arrange
        BufferedImage expected = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        BufferedImage actual = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        // Assume that actual image has some differences with the expected image
        // ... Code to modify pixels in the actual image ...
        ImageComparison imageComparison = new ImageComparison(expected, actual);

        // Act
        ImageComparisonResult result = imageComparison.simpleComparison();

        // Assert
        assertFalse(result.isSizeMismatch(), "Images should have same sizes");
        assertTrue(result.isMismatch(), "Images should have some differences");
        assertEquals(0, result.getDifferencePercent(), "Difference should be 0%");
    }

    @Test
    public void testSimpleComparisonEqualImagesButDifferentTypes() {
        // Arrange
        BufferedImage expected = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        BufferedImage actual = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        ImageComparison imageComparison = new ImageComparison(expected, actual);

        // Act
        ImageComparisonResult result = imageComparison.simpleComparison();

        // Assert
        assertFalse(result.isSizeMismatch(), "Images should have same sizes");
        assertFalse(result.isMismatch(), "Images should not have any differences");
        assertEquals(0, result.getDifferencePercent(), "Difference should be 0%");
    }

    @Test
    public void testSimpleComparisonDifferentImagesWithSameSize() {
        // Arrange
        BufferedImage expected = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        BufferedImage actual = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        // Assume that actual image has some differences with the expected image
        // ... Code to modify pixels in the actual image ...
        ImageComparison imageComparison = new ImageComparison(expected, actual);

        // Act
        ImageComparisonResult result = imageComparison.simpleComparison();

        // Assert
        assertFalse(result.isSizeMismatch(), "Images should have same sizes");
        assertTrue(result.isMismatch(), "Images should have some differences");
        assertNotEquals(0, result.getDifferencePercent(), "Difference should be greater than 0%");
    }
}
