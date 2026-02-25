package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import java.awt.Color;

public class getExcludedRectangleColorTest {

    private ImageComparison imageComparison;

    @BeforeEach
    public void setUp() {
        imageComparison = new ImageComparison(null, null, null);
    }

    @Test
    public void testGetExcludedRectangleColor() {
        Color expected = null; 
        Color actual = imageComparison.getExcludedRectangleColor();
        assertEquals(expected, actual);
    }

    @Test
    public void testGetExcludedRectangleColorReturnsColorFromConstructor() {
        Color expected = new Color(255, 0, 0); 
        imageComparison = new ImageComparison(expected);
        Color actual = imageComparison.getExcludedRectangleColor();
        assertEquals(expected, actual);
    }

    @Test
    public void testGetExcludedRectangleColorReturnsDefaultColorIfNotSet() {
        Color expected = Color.WHITE; 
        Color actual = imageComparison.getExcludedRectangleColor();
        assertEquals(expected, actual);
    }
}
