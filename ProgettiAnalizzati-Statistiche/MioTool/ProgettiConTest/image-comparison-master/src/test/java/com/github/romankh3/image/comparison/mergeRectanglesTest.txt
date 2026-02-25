package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import java.util.ArrayList;
import java.util.List;

public class mergeRectanglesTest {

    @Test
    void testMergeRectangles() {
        Rectangle rectangle1 = new Rectangle(0, 0, 10, 10);
        Rectangle rectangle2 = new Rectangle(5, 5, 15, 15);
        Rectangle expectedRectangle = new Rectangle(0, 0, 15, 15);
        ImageComparison imageComparison = new ImageComparison();
        Rectangle actualRectangle = imageComparison.mergeRectangles(imageComparison.mergeRectangles(rectangle1, rectangle2));
        assertEquals(expectedRectangle, actualRectangle);
    }

    @Test
    void testMergeRectangles_WithEmptyRectangles() {
        List<Rectangle> rectangles = new ArrayList<>();
        ImageComparison imageComparison = new ImageComparison();
        Rectangle actualRectangle = imageComparison.mergeRectangles(imageComparison.mergeRectangles(rectangles));
        assertNull(actualRectangle);
    }

}
