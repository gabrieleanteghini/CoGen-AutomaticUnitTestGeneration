package com.github.romankh3.image.comparison.model;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Point;

import org.junit.jupiter.api.*;

public class createZeroTest {

    @Test
    public void testCreateZero() {
        Rectangle rectangle = Rectangle.createZero();
        assertNotNull(rectangle);
        assertEquals(0, rectangle.getMinPoint().getX());
        assertEquals(0, rectangle.getMinPoint().getY());
        assertEquals(0, rectangle.getMaxPoint().getX());
        assertEquals(0, rectangle.getMaxPoint().getY());
    }

    @Test
    public void testCreateZeroWithDifferentCoordinates() {
        Rectangle rectangle = Rectangle.createZero();
        rectangle.setMinPoint(new Point(1, 2));
        rectangle.setMaxPoint(new Point(3, 4));
        assertEquals(1, rectangle.getMinPoint().getX());
        assertEquals(2, rectangle.getMinPoint().getY());
        assertEquals(3, rectangle.getMaxPoint().getX());
        assertEquals(4, rectangle.getMaxPoint().getY());
    }

    @Test
    public void testCreateZeroWithNegativeCoordinates() {
        Rectangle rectangle = Rectangle.createZero();
        rectangle.setMinPoint(new Point(-1, -2));
        rectangle.setMaxPoint(new Point(-3, -4));
        assertEquals(-1, rectangle.getMinPoint().getX());
        assertEquals(-2, rectangle.getMinPoint().getY());
        assertEquals(-3, rectangle.getMaxPoint().getX());
        assertEquals(-4, rectangle.getMaxPoint().getY());
    }

    @Test
    public void testCreateZeroWithLargeCoordinates() {
        Rectangle rectangle = Rectangle.createZero();
        rectangle.setMinPoint(new Point(1000, 2000));
        rectangle.setMaxPoint(new Point(3000, 4000));
        assertEquals(1000, rectangle.getMinPoint().getX());
        assertEquals(2000, rectangle.getMinPoint().getY());
        assertEquals(3000, rectangle.getMaxPoint().getX());
        assertEquals(4000, rectangle.getMaxPoint().getY());
    }
}
