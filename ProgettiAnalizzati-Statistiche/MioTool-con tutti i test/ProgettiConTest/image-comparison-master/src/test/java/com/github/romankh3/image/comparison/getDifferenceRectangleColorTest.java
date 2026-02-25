package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Color;

import org.junit.jupiter.api.*;

public class getDifferenceRectangleColorTest {

    private ImageComparison imageComparison;

    @BeforeEach
    void setUp() {
        imageComparison = new ImageComparison(null, null, null);
    }

    @Test
    void testGetDifferenceRectangleColor() {
        Color expectedColor = Color.BLACK; // Change the expected color as per your requirement
        Color actualColor = imageComparison.getDifferenceRectangleColor();
        assertEquals(expectedColor, actualColor);
    }

    @Test
    void testDefaultDifferenceRectangleColor() {
        Color expectedColor = Color.BLACK;
        Color actualColor = imageComparison.getDifferenceRectangleColor();
        assertEquals(expectedColor, actualColor);
    }

    @Test
    void testSetDifferenceRectangleColor() {
        Color expectedColor = Color.RED;
        imageComparison.setDifferenceRectangleColor(expectedColor);
        Color actualColor = imageComparison.getDifferenceRectangleColor();
        assertEquals(expectedColor, actualColor);
    }

    @Test
    void testNullDifferenceRectangleColor() {
        Color expectedColor = null;
        imageComparison.setDifferenceRectangleColor(expectedColor);
        Color actualColor = imageComparison.getDifferenceRectangleColor();
        assertEquals(expectedColor, actualColor);
    }
}
