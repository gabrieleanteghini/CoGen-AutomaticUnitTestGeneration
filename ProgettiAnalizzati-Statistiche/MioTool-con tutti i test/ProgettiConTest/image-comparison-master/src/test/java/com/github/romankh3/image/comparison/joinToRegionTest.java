package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class joinToRegionTest {

    private ImageComparison imageComparison;

    @BeforeEach
    public void setUp() {
        imageComparison = new ImageComparison();
    }

    @Test
    public void testJoinToRegion_withPositiveCoordinates() {
        assertDoesNotThrow(() -> {
            imageComparison.joinToRegion(1, 1);
        });
    }

    @Test
    public void testJoinToRegion_withZeroCoordinates() {
        assertDoesNotThrow(() -> {
            imageComparison.joinToRegion(0, 0);
        });
    }

    @Test
    public void testJoinToRegion_withNegativeCoordinates() {
        assertDoesNotThrow(() -> {
            imageComparison.joinToRegion(-1, -1);
        });
    }
    
    @Test
    public void testJoinToRegion_withLargeCoordinates() {
        assertDoesNotThrow(() -> {
            imageComparison.joinToRegion(100, 200);
        });
    }

    @Test
    public void testJoinToRegion_withEqualCoordinates() {
        assertDoesNotThrow(() -> {
            imageComparison.joinToRegion(5, 5);
        });
    }

    @Test
    public void testJoinToRegion_withPositiveAndNegativeCoordinates() {
        assertDoesNotThrow(() -> {
            imageComparison.joinToRegion(-5, 5);
        });
    }

    @Test
    public void testJoinToRegion_withZeroAndPositiveCoordinates() {
        assertDoesNotThrow(() -> {
            imageComparison.joinToRegion(0, 5);
        });
    }
}
