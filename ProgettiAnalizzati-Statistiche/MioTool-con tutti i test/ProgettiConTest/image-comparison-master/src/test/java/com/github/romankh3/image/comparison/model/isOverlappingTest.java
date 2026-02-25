package com.github.romankh3.image.comparison.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class isOverlappingTest {

    @Test
    public void testIsOverlapping_OverlappingRectangles_ReturnsTrue() {
        // Arrange
        Rectangle rectangle1 = new Rectangle(0, 0, 5, 5);
        Rectangle rectangle2 = new Rectangle(3, 3, 8, 8);

        // Act
        boolean result = rectangle1.isOverlapping(rectangle2);

        // Assert
        assertTrue(result);
    }

    @Test
    public void testIsOverlapping_NonOverlappingRectangles_ReturnsFalse() {
        // Arrange
        Rectangle rectangle1 = new Rectangle(0, 0, 5, 5);
        Rectangle rectangle2 = new Rectangle(6, 6, 10, 10);

        // Act
        boolean result = rectangle1.isOverlapping(rectangle2);

        // Assert
        assertFalse(result);
    }

    @Test
    public void testIsOverlapping_RectanglesWithSameTopLeftCorner_ReturnsTrue() {
        // Arrange
        Rectangle rectangle1 = new Rectangle(0, 0, 5, 5);
        Rectangle rectangle2 = new Rectangle(0, 0, 10, 10);

        // Act
        boolean result = rectangle1.isOverlapping(rectangle2);

        // Assert
        assertTrue(result);
    }

    @Test
    public void testIsOverlapping_RectangleInsideAnotherRectangle_ReturnsTrue() {
        // Arrange
        Rectangle rectangle1 = new Rectangle(0, 0, 10, 10);
        Rectangle rectangle2 = new Rectangle(2, 2, 8, 8);

        // Act
        boolean result = rectangle1.isOverlapping(rectangle2);

        // Assert
        assertTrue(result);
    }

    @Test
    public void testIsOverlapping_RectangleWithSamePoints_ReturnsTrue() {
        // Arrange
        Rectangle rectangle1 = new Rectangle(0, 0, 5, 5);
        Rectangle rectangle2 = new Rectangle(rectangle1);

        // Act
        boolean result = rectangle1.isOverlapping(rectangle2);

        // Assert
        assertTrue(result);
    }

    @Test
    public void testIsOverlapping_OverlappingRectangles2_ReturnsTrue() {
        // Arrange
        Rectangle rectangle1 = new Rectangle(2, 2, 7, 7);
        Rectangle rectangle2 = new Rectangle(4, 5, 9, 10);

        // Act
        boolean result = rectangle1.isOverlapping(rectangle2);

        // Assert
        assertTrue(result);
    }

    @Test
    public void testIsOverlapping_NonOverlappingRectangles2_ReturnsFalse() {
        // Arrange
        Rectangle rectangle1 = new Rectangle(0, 0, 5, 5);
        Rectangle rectangle2 = new Rectangle(7, 7, 12, 12);

        // Act
        boolean result = rectangle1.isOverlapping(rectangle2);

        // Assert
        assertFalse(result);
    }

    @Test
    public void testIsOverlapping_RectanglesWithSameBottomRightCorner_ReturnsTrue() {
        // Arrange
        Rectangle rectangle1 = new Rectangle(0, 0, 5, 5);
        Rectangle rectangle2 = new Rectangle(2, 2, 5, 5);

        // Act
        boolean result = rectangle1.isOverlapping(rectangle2);

        // Assert
        assertTrue(result);
    }

}
