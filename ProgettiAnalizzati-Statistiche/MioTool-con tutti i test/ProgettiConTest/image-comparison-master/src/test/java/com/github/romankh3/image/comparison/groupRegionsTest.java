package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class groupRegionsTest {
    private ImageComparison imageComparison;

    @BeforeEach
    void setUp() {
        imageComparison = new ImageComparison(null, null, null);
    }

    @Test
    void testGroupRegions_SingleRegion() {
        int[][] matrix = {{1, 1, 1},
                          {1, 1, 1},
                          {1, 1, 1}};

        imageComparison.setMatrix(matrix);
        imageComparison.groupRegions();

        int expected = 1;
        int actual = imageComparison.getRegionCount();

        assertEquals(expected, actual);
    }

    @Test
    void testGroupRegions_MultipleRegions() {
        int[][] matrix = {{1, 0, 0},
                          {1, 0, 1},
                          {0, 0, 1}};

        imageComparison.setMatrix(matrix);
        imageComparison.groupRegions();

        int expected = 3;
        int actual = imageComparison.getRegionCount();

        assertEquals(expected, actual);
    }

    @Test
    void testGroupRegions_NoRegions() {
        int[][] matrix = {{0, 0, 0},
                          {0, 0, 0},
                          {0, 0, 0}};

        imageComparison.setMatrix(matrix);
        imageComparison.groupRegions();

        int expected = 0;
        int actual = imageComparison.getRegionCount();

        assertEquals(expected, actual);
    }

    @Test
    void testGroupRegions_SeparateRegions() {
        int[][] matrix = {{1, 0, 0},
                          {0, 1, 0},
                          {0, 0, 1}};

        imageComparison.setMatrix(matrix);
        imageComparison.groupRegions();

        int expected = 3;
        int actual = imageComparison.getRegionCount();

        assertEquals(expected, actual);
    }

    @Test
    void testGroupRegions_SingleRegionWithHoles() {
        int[][] matrix = {{1, 1, 1},
                          {1, 0, 1},
                          {1, 1, 1}};

        imageComparison.setMatrix(matrix);
        imageComparison.groupRegions();

        int expected = 1;
        int actual = imageComparison.getRegionCount();

        assertEquals(expected, actual);
    }

    @Test
    void testGroupRegions_NoMatrix() {
        int[][] matrix = {};

        imageComparison.setMatrix(matrix);
        imageComparison.groupRegions();

        int expected = 0;
        int actual = imageComparison.getRegionCount();

        assertEquals(expected, actual);
    }
}
