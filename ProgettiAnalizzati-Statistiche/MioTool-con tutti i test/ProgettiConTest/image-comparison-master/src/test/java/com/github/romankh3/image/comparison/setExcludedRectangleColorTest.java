package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Color;

import org.junit.jupiter.api.*;

public class setExcludedRectangleColorTest {

    private ImageComparison imageComparison;
    
    @BeforeEach
    public void setUp() {
        imageComparison = new ImageComparison(null, null, null);
    }

    @Test
    public void testSetExcludedRectangleColor() {
        // Given
        Color expectedColor = Color.RED;

        // When
        ImageComparison result = imageComparison.setExcludedRectangleColor(expectedColor);

        // Then
        assertEquals(expectedColor, result.getExcludedRectangleColor());
    }
}
