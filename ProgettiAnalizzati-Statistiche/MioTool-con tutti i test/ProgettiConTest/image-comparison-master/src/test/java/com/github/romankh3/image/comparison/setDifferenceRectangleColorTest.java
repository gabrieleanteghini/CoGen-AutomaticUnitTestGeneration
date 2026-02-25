package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.awt.Color;

public class setDifferenceRectangleColorTest {

    private ImageComparison imageComparison;

    @BeforeEach
    public void setUp() {
        imageComparison = new ImageComparison(null, null, null);
    }

    @Test
    public void testSetDifferenceRectangleColor() {
        // Setup
        Color differenceRectangleColor = Color.RED;

        // Execute
        ImageComparison result = imageComparison.setDifferenceRectangleColor(differenceRectangleColor);

        // Verify
        assertEquals(differenceRectangleColor, result.getDifferenceRectangleColor());
    }
}
