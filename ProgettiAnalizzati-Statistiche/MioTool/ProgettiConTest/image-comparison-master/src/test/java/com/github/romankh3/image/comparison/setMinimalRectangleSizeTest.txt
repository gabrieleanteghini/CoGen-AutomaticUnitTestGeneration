package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setMinimalRectangleSizeTest {

    @Test
    public void testSetMinimalRectangleSize() {
        ImageComparison imageComparison = new ImageComparison();
        Integer minimalRectangleSize = 10;

        ImageComparison result = imageComparison.setMinimalRectangleSize(minimalRectangleSize);

        assertEquals(minimalRectangleSize, result.minimalRectangleSize);
        assertSame(imageComparison, result);
    }

}
