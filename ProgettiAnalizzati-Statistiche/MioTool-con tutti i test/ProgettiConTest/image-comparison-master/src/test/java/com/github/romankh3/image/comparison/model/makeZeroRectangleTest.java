package com.github.romankh3.image.comparison.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import java.awt.Point;

public class makeZeroRectangleTest {

    private Rectangle rectangle;

    @BeforeEach
    public void setUp() {
        rectangle = new Rectangle(rectangle);
    }

    @Test
    public void testMakeZeroRectangle() {
        rectangle.makeZeroRectangle();
        Point minPoint = rectangle.getMinPoint();
        Point maxPoint = rectangle.getMaxPoint();

        assertEquals(new Point(0, 0), minPoint);
        assertEquals(new Point(0, 0), maxPoint);
    }

    @Test
    public void testMakeZeroRectangleWithExistingPoints() {
        rectangle.setMinPoint(new Point(1, 1));
        rectangle.setMaxPoint(new Point(2, 2));

        rectangle.makeZeroRectangle();

        assertEquals(new Point(0, 0), rectangle.getMinPoint());
        assertEquals(new Point(0, 0), rectangle.getMaxPoint());
    }

    @Test
    public void testMakeZeroRectangleWithNegativePoints() {
        rectangle.setMinPoint(new Point(-1, -1));
        rectangle.setMaxPoint(new Point(1, 1));

        rectangle.makeZeroRectangle();

        assertEquals(new Point(0, 0), rectangle.getMinPoint());
        assertEquals(new Point(0, 0), rectangle.getMaxPoint());
    }
}
