package com.github.romankh3.image.comparison.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class getActualTest {

    @Test
    public void testGetActual() {
        // Arrange
        BufferedImage expected = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        BufferedImage actual = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        ImageComparisonResult result = ImageComparisonResult.defaultMatchResult(expected, actual);

        // Act
        BufferedImage actualImage = result.getActual();

        // Assert
        assertEquals(actual, actualImage);
    }
}
