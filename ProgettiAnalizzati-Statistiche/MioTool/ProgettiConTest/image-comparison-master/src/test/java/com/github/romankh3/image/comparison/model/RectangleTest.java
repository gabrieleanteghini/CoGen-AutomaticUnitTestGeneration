package com.github.romankh3.image.comparison.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import java.awt.Point;

public class RectangleTest {

    @Test
    public void testRectangleConstructor() {
        Rectangle rectangle = new Rectangle(1, 2, 3, 4);

        // Test the minPoint coordinates
        assertEquals(1, rectangle.getMinPoint().x);
        assertEquals(2, rectangle.getMinPoint().y);

        // Test the maxPoint coordinates
        assertEquals(3, rectangle.getMaxPoint().x);
        assertEquals(4, rectangle.getMaxPoint().y);
    }


    @Test
    public void testRectangleGetWidth() {
        Rectangle rectangle = new Rectangle(1, 2, 3, 4);

        // Test the width of the rectangle
        assertEquals(3, rectangle.getWidth());
    }

    @Test
    public void testRectangleGetHeight() {
        Rectangle rectangle = new Rectangle(1, 2, 3, 4);

        // Test the height of the rectangle
        assertEquals(3, rectangle.getHeight());
    }

    @Test
    public void testRectangleContainsPoint() {
        Rectangle rectangle = new Rectangle(1, 2, 3, 4);

        // Test a point that is inside the rectangle
        Point insidePoint = new Point(2, 3);
        assertTrue(rectangle.containsPoint(insidePoint));

        // Test a point that is on the border of the rectangle
        Point borderPoint = new Point(1, 2);
        assertTrue(rectangle.containsPoint(borderPoint));

        // Test a point that is outside the rectangle
        Point outsidePoint = new Point(5, 6);
        assertFalse(rectangle.containsPoint(outsidePoint));
    }
}
