package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getMinimalRectangleSizeTest {

    private ImageComparison imageComparison;

    @BeforeEach
    public void setUp() {
        imageComparison = new ImageComparison(null, null, null);
    }

    @Test
    public void testGetMinimalRectangleSize() {
        Integer minimalRectangleSize = imageComparison.getMinimalRectangleSize();
        assertNull(minimalRectangleSize);
    }

    @Test
    public void testGetMinimalRectangleSizeNonNull() {
        imageComparison.setMinimalRectangleSize(7);
        Integer minimalRectangleSize = imageComparison.getMinimalRectangleSize();
        assertNotNull(minimalRectangleSize);
        assertEquals(7, minimalRectangleSize);
    }

    @Test
    public void testGetMinimalRectangleSizeNegativeValue() {
        imageComparison.setMinimalRectangleSize(-5);
        Integer minimalRectangleSize = imageComparison.getMinimalRectangleSize();
        assertNotNull(minimalRectangleSize);
        assertEquals(-5, minimalRectangleSize);
    }

    @Test
    public void testGetMinimalRectangleSizeZero() {
        imageComparison.setMinimalRectangleSize(0);
        Integer minimalRectangleSize = imageComparison.getMinimalRectangleSize();
        assertNotNull(minimalRectangleSize);
        assertEquals(0, minimalRectangleSize);
    }
}
