package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setRectangleLineWidthTest {

    private ImageComparison imageComparison;

    @BeforeEach
    public void setUp() {
        imageComparison = new ImageComparison(null, null, null);
    }

    @Test
    public void testSetRectangleLineWidth() {
        int rectangleLineWidth = 5;
        ImageComparison result = imageComparison.setRectangleLineWidth(rectangleLineWidth);
        assertEquals(rectangleLineWidth, result.getRectangleLineWidth());
    }
}
