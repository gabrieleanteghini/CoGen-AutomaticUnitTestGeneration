package com.github.romankh3.image.comparison.model;


import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class hashCodeTest {

    @Test
    void testHashCode() {
        Rectangle rectangle1 = new Rectangle(0, 0, 5, 5);
        Rectangle rectangle2 = new Rectangle(0, 0, 5, 5);
        Rectangle rectangle3 = new Rectangle(0, 0, 10, 10);

        // Test equal rectangles
        assertEquals(rectangle1.hashCode(), rectangle2.hashCode());

        // Test unequal rectangles
        assertNotEquals(rectangle1.hashCode(), rectangle3.hashCode());

        // Test default rectangle
        Rectangle defaultRectangle = Rectangle.createDefault();
        Rectangle newDefaultRectangle = Rectangle.createDefault();
        assertEquals(defaultRectangle.hashCode(), newDefaultRectangle.hashCode());

        // Test zero rectangle
        Rectangle zeroRectangle = Rectangle.createZero();
        Rectangle newZeroRectangle = Rectangle.createZero();
        assertEquals(zeroRectangle.hashCode(), newZeroRectangle.hashCode());

        // Test overlapping rectangles
        Rectangle overlappingRectangle1 = new Rectangle(0, 0, 5, 5);
        Rectangle overlappingRectangle2 = new Rectangle(3, 3, 8, 8);
        Rectangle overlappingRectangle3 = new Rectangle(6, 6, 10, 10);
        assertNotEquals(overlappingRectangle1.hashCode(), overlappingRectangle2.hashCode());
        assertNotEquals(overlappingRectangle2.hashCode(), overlappingRectangle3.hashCode());
        assertNotEquals(overlappingRectangle1.hashCode(), overlappingRectangle3.hashCode());
    }
}
