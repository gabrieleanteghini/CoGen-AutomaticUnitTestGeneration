package com.github.romankh3.image.comparison.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getWidthTest {

    @Test
    public void testGetWidth() {
        // Create a Rectangle with min point (0,0) and max point (5,10)
        Rectangle rectangle = new Rectangle(0, 0, 5, 10);
        int width = rectangle.getWidth();
        assertEquals(6, width);
    }

    @Test
    public void testGetWidth_ZeroWidth() {
        // Create a Rectangle with min point (0,0) and max point (0,0)
        Rectangle rectangle = new Rectangle(0, 0, 0, 0);
        int width = rectangle.getWidth();
        assertEquals(1, width);
    }

    @Test
    public void testGetWidth_NegativeWidth() {
        // Create a Rectangle with min point (5,5) and max point (0,10)
        Rectangle rectangle = new Rectangle(5, 5, 0, 10);
        int width = rectangle.getWidth();
        assertEquals(-4, width);
    }

    @Test
    public void testGetWidth_ZeroCoordinates() {
        // Create a Rectangle with min point (0,0) and max point (0,10)
        Rectangle rectangle = new Rectangle(0, 0, 0, 10);
        int width = rectangle.getWidth();
        assertEquals(1, width);
    }

    @Test
    public void testGetWidth_NegativeCoordinates() {
        // Create a Rectangle with min point (-5,-5) and max point (-2,-2)
        Rectangle rectangle = new Rectangle(-5, -5, -2, -2);
        int width = rectangle.getWidth();
        assertEquals(4, width);
    }

    @Test
    public void testGetWidth_LargeCoordinates() {
        // Create a Rectangle with min point (0,0) and max point (1000,1000)
        Rectangle rectangle = new Rectangle(0, 0, 1000, 1000);
        int width = rectangle.getWidth();
        assertEquals(1001, width);
    }
}
