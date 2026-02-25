package com.github.romankh3.image.comparison.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class equalsTest {

    @Test
    public void testEquals_NullObject_ReturnsFalse() {
        Rectangle rectangle = Rectangle.createDefault();
        assertFalse(rectangle.equals(null));
    }

    @Test
    public void testEquals_SameRectangle_ReturnsTrue() {
        Rectangle rectangle = new Rectangle(1, 1, 3, 3);
        assertTrue(rectangle.equals(rectangle));
    }

    @Test
    public void testEquals_RectangleWithDifferentMinPoint_ReturnsFalse() {
        Rectangle rectangle1 = new Rectangle(1, 1, 3, 3);
        Rectangle rectangle2 = new Rectangle(0, 1, 3, 3);
        assertFalse(rectangle1.equals(rectangle2));
    }

    @Test
    public void testEquals_RectangleWithDifferentMaxPoint_ReturnsFalse() {
        Rectangle rectangle1 = new Rectangle(1, 1, 3, 3);
        Rectangle rectangle2 = new Rectangle(1, 1, 4, 3);
        assertFalse(rectangle1.equals(rectangle2));
    }

    @Test
    public void testEquals_RectangleWithDifferentMinAndMaxPoints_ReturnsFalse() {
        Rectangle rectangle1 = new Rectangle(1, 1, 3, 3);
        Rectangle rectangle2 = new Rectangle(0, 0, 4, 4);
        assertFalse(rectangle1.equals(rectangle2));
    }

    @Test
    public void testEquals_RectangleWithSameMinAndMaxPoints_ReturnsTrue() {
        Rectangle rectangle1 = new Rectangle(1, 1, 3, 3);
        Rectangle rectangle2 = new Rectangle(1, 1, 3, 3);
        assertTrue(rectangle1.equals(rectangle2));
    }
}
