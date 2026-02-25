package com.github.romankh3.image.comparison.model;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Point;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class containsPointTest {

    private Rectangle rectangle;

    @BeforeEach
    void setUp() {
        rectangle = new Rectangle(0, 0, 4, 4);
    }

    @Test
    void testContainsPoint_WhenPointIsInside_ReturnsTrue() {
        Point point = new Point(2, 2);
        assertTrue(rectangle.containsPoint(point));
    }

    @Test
    void testContainsPoint_WhenPointIsOnLeftEdge_ReturnsTrue() {
        Point point = new Point(0, 2);
        assertTrue(rectangle.containsPoint(point));
    }

    @Test
    void testContainsPoint_WhenPointIsOnRightEdge_ReturnsTrue() {
        Point point = new Point(4, 2);
        assertTrue(rectangle.containsPoint(point));
    }

    @Test
    void testContainsPoint_WhenPointIsOnTopEdge_ReturnsTrue() {
        Point point = new Point(2, 0);
        assertTrue(rectangle.containsPoint(point));
    }

    @Test
    void testContainsPoint_WhenPointIsOnBottomEdge_ReturnsTrue() {
        Point point = new Point(2, 4);
        assertTrue(rectangle.containsPoint(point));
    }

    @Test
    void testContainsPoint_WhenPointIsOutside_ReturnsFalse() {
        Point point = new Point(5, 5);
        assertFalse(rectangle.containsPoint(point));
    }

    @Test
    void testContainsPoint_WhenPointIsOnBottomLeftCorner_ReturnsTrue() {
        Point point = new Point(0, 4);
        assertTrue(rectangle.containsPoint(point));
    }

    @Test
    void testContainsPoint_WhenPointIsOnBottomRightCorner_ReturnsTrue() {
        Point point = new Point(4, 4);
        assertTrue(rectangle.containsPoint(point));
    }

    @Test
    void testContainsPoint_WhenPointIsOnTopLeftCorner_ReturnsTrue() {
        Point point = new Point(0, 0);
        assertTrue(rectangle.containsPoint(point));
    }

    @Test
    void testContainsPoint_WhenPointIsOnTopRightCorner_ReturnsTrue() {
        Point point = new Point(4, 0);
        assertTrue(rectangle.containsPoint(point));
    }

    @Test
    void testContainsPoint_WhenPointIsOutsideRight_ReturnsFalse() {
        Point point = new Point(6, 2);
        assertFalse(rectangle.containsPoint(point));
    }

    @Test
    void testContainsPoint_WhenPointIsOutsideBottom_ReturnsFalse() {
        Point point = new Point(2, 6);
        assertFalse(rectangle.containsPoint(point));
    }

    @Test
    void testContainsPoint_WhenPointIsNull_ReturnsFalse() {
        assertFalse(rectangle.containsPoint(null));
    }

    @Test
    void testContainsPoint_WhenPointXIsGreaterThanMaxX_ReturnsFalse() {
        Point point = new Point(5, 2);
        assertFalse(rectangle.containsPoint(point));
    }

    @Test
    void testContainsPoint_WhenPointXIsLessThanMinX_ReturnsFalse() {
        Point point = new Point(-1, 2);
        assertFalse(rectangle.containsPoint(point));
    }

    @Test
    void testContainsPoint_WhenPointYIsGreaterThanMaxY_ReturnsFalse() {
        Point point = new Point(2, 5);
        assertFalse(rectangle.containsPoint(point));
    }

    @Test
    void testContainsPoint_WhenPointYIsLessThanMinY_ReturnsFalse() {
        Point point = new Point(2, -1);
        assertFalse(rectangle.containsPoint(point));
    }
}
