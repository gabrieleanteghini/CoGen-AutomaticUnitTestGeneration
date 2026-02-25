package com.github.romankh3.image.comparison.model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.*;

public class setRectanglesTest {

    @Test
    public void testSetRectangles() {
        // Arrange
        ImageComparisonResult result = new ImageComparisonResult();
        List<Rectangle> rectangles = new ArrayList<>();

        // Act
        ImageComparisonResult updatedResult = result.setRectangles(rectangles);

        // Assert
        assertEquals(rectangles, updatedResult.getRectangles());
        assertSame(rectangles, updatedResult.getRectangles());
    }
}
