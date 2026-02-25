package com.github.romankh3.image.comparison.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class getHeightTest {

    private Rectangle rectangle;

    @BeforeEach
    public void setUp() {
        rectangle = new Rectangle(0, 0, 2, 4);
    }

    @Test
    public void testGetHeight() {
        // Test 1: Rectangle with height 0
        Rectangle rectangle1 = new Rectangle(0, 0, 2, 0);
        assertEquals(1, rectangle1.getHeight());

        // Test 2: Rectangle with height 5
        Rectangle rectangle2 = new Rectangle(0, 0, 2, 4);
        assertEquals(5, rectangle2.getHeight());

        // Test 3: Rectangle with negative height
        Rectangle rectangle3 = new Rectangle(0, 4, 2, 0);
        assertEquals(-3, rectangle3.getHeight());

        // Test 4: Rectangle with height 1
        Rectangle rectangle4 = new Rectangle(0, 0, 2, 1);
        assertEquals(2, rectangle4.getHeight());

        // Test 5: Rectangle with height 10
        Rectangle rectangle5 = new Rectangle(-5, -10, 5, 0);
        assertEquals(11, rectangle5.getHeight());
    }

    @Test
    public void testGetHeight_Square() {
        // Test 6: Rectangle with height 5 and width 5 (square)
        Rectangle square = new Rectangle(0, 0, 4, 4);
        assertEquals(5, square.getHeight());
        assertNotEquals(4, square.getHeight());
    }

    @Test
    public void testGetHeight_NegativeHeight() {
        // Test 7: Rectangle with negative height and positive width
        Rectangle negativeHeight = new Rectangle(0, 4, 2, 0);
        assertEquals(-3, negativeHeight.getHeight());
        assertNotEquals(3, negativeHeight.getHeight());
    }

    @Test
    public void testGetHeight_SinglePoint() {
        // Test 8: Rectangle with single point (both x and y coordinates are the same)
        Rectangle singlePoint = new Rectangle(1, 1, 1, 1);
        assertEquals(1, singlePoint.getHeight());
        assertNotEquals(0, singlePoint.getHeight());
    }
}
