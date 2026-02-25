package com.github.romankh3.image.comparison.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

public class containsTest {

    @Test
    void testContains_ShouldReturnTrue_WhenPointIsInExcludedAreas() {
        Rectangle rectangle1 = new Rectangle(new Point(0, 0), new Point(10, 10));
        Rectangle rectangle2 = new Rectangle(new Point(20, 20), new Point(30, 30));
        List<Rectangle> excluded = new ArrayList<>();
        excluded.add(rectangle1);
        excluded.add(rectangle2);

        ExcludedAreas excludedAreas = new ExcludedAreas(excluded);
        Point point = new Point(5, 5);

        boolean result = excludedAreas.contains(point);

        assertTrue(result);
    }

    @Test
    void testContains_ShouldReturnFalse_WhenPointIsNotInExcludedAreas() {
        Rectangle rectangle1 = new Rectangle(new Point(0, 0), new Point(10, 10));
        Rectangle rectangle2 = new Rectangle(new Point(20, 20), new Point(30, 30));
        List<Rectangle> excluded = new ArrayList<>();
        excluded.add(rectangle1);
        excluded.add(rectangle2);

        ExcludedAreas excludedAreas = new ExcludedAreas(excluded);
        Point point = new Point(15, 15);

        boolean result = excludedAreas.contains(point);

        assertFalse(result);
    }
    
    // Additional tests
    
    @Test
    void testContains_ShouldReturnFalse_WhenPointIsNull() {
        Rectangle rectangle1 = new Rectangle(new Point(0, 0), new Point(10, 10));
        List<Rectangle> excluded = new ArrayList<>();
        excluded.add(rectangle1);

        ExcludedAreas excludedAreas = new ExcludedAreas(excluded);
        Point point = null;

        boolean result = excludedAreas.contains(point);

        assertFalse(result);
    }
    
    @Test
    void testContains_ShouldReturnFalse_WhenExcludedAreasIsEmpty() {
        List<Rectangle> excluded = new ArrayList<>();

        ExcludedAreas excludedAreas = new ExcludedAreas(excluded);
        Point point = new Point(5, 5);

        boolean result = excludedAreas.contains(point);

        assertFalse(result);
    }
    
    @Test
    void testContains_ShouldReturnFalse_WhenPointIsInMultipleExcludedAreas() {
        Rectangle rectangle1 = new Rectangle(new Point(0, 0), new Point(10, 10));
        Rectangle rectangle2 = new Rectangle(new Point(5, 5), new Point(15, 15));
        List<Rectangle> excluded = new ArrayList<>();
        excluded.add(rectangle1);
        excluded.add(rectangle2);

        ExcludedAreas excludedAreas = new ExcludedAreas(excluded);
        Point point = new Point(5, 5);

        boolean result = excludedAreas.contains(point);

        assertTrue(result);
    }
}
