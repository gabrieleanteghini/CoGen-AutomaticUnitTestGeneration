package com.github.romankh3.image.comparison.model;

import static org.junit.jupiter.api.Assertions.*;
import java.awt.Point;
import org.junit.jupiter.api.Test;

public class setMaxPointTest {

    @Test
    public void testSetMaxPoint() {
        // Create a Rectangle object
        Rectangle rectangle = new Rectangle(rectangle);

        // Create a Point object
        Point maxPoint = new Point(5, 10);

        // Set the maxPoint of the rectangle
        rectangle.setMaxPoint(maxPoint);

        // Check if the maxPoint of the rectangle is set correctly
        assertEquals(maxPoint, rectangle.getMaxPoint());
    }
}
