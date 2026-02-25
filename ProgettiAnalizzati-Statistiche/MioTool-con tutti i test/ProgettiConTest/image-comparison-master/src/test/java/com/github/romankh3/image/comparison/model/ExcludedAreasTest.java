package com.github.romankh3.image.comparison.model;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Point;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.github.romankh3.image.comparison.model.ExcludedAreas;
import com.github.romankh3.image.comparison.model.Rectangle;

public class ExcludedAreasTest {

    private List<Rectangle> excludedList;

    @Test
    void testContains_ShouldReturnTrue() {
        // arrange
        ExcludedAreas excludedAreas = new ExcludedAreas(excludedList);
        Point point = new Point(5, 5);

        // act
        boolean contains = excludedAreas.contains(point);

        // assert
        assertTrue(contains);
    }

    @Test
    void testContains_ShouldReturnFalse() {
        // arrange
        ExcludedAreas excludedAreas = new ExcludedAreas(excludedList);
        Point point = new Point(15, 15);

        // act
        boolean contains = excludedAreas.contains(point);

        // assert
        assertFalse(contains);
    }
}
