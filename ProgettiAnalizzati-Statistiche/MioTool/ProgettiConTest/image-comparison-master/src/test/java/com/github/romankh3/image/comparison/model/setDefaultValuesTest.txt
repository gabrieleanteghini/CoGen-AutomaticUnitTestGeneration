package com.github.romankh3.image.comparison.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import java.awt.Point;

public class setDefaultValuesTest {

    private Rectangle rectangle;

    @BeforeEach
    public void setUp() {
        rectangle = new Rectangle(rectangle);
    }

    @Test
    public void testSetDefaultValues() {
        // Given
        int expectedMaxX = Integer.MIN_VALUE;
        int expectedMaxY = Integer.MIN_VALUE;
        int expectedMinX = Integer.MAX_VALUE;
        int expectedMinY = Integer.MAX_VALUE;

        // When
        rectangle.setDefaultValues();

        // Then
        assertEquals(expectedMaxX, rectangle.getMaxPoint().x);
        assertEquals(expectedMaxY, rectangle.getMaxPoint().y);
        assertEquals(expectedMinX, rectangle.getMinPoint().x);
        assertEquals(expectedMinY, rectangle.getMinPoint().y);
    }

    @Test
    public void testSetDefaultValuesAgain() {
        // Given
        int expectedMaxX = Integer.MIN_VALUE;
        int expectedMaxY = Integer.MIN_VALUE;
        int expectedMinX = Integer.MAX_VALUE;
        int expectedMinY = Integer.MAX_VALUE;

        // When
        rectangle.setMaxPoint(new Point(Integer.MAX_VALUE, Integer.MAX_VALUE));
        rectangle.setMinPoint(new Point(Integer.MIN_VALUE, Integer.MIN_VALUE));
        rectangle.setDefaultValues();

        // Then
        assertEquals(expectedMaxX, rectangle.getMaxPoint().x);
        assertEquals(expectedMaxY, rectangle.getMaxPoint().y);
        assertEquals(expectedMinX, rectangle.getMinPoint().x);
        assertEquals(expectedMinY, rectangle.getMinPoint().y);
    }

    @Test
    public void testSetDefaultValuesWithNonEmptyRectangle() {
        // Given
        int expectedMaxX = Integer.MIN_VALUE;
        int expectedMaxY = Integer.MIN_VALUE;
        int expectedMinX = Integer.MAX_VALUE;
        int expectedMinY = Integer.MAX_VALUE;

        // When
        rectangle.setMaxPoint(new Point(10, 10));
        rectangle.setMinPoint(new Point(5, 5));
        rectangle.setDefaultValues();

        // Then
        assertEquals(expectedMaxX, rectangle.getMaxPoint().x);
        assertEquals(expectedMaxY, rectangle.getMaxPoint().y);
        assertEquals(expectedMinX, rectangle.getMinPoint().x);
        assertEquals(expectedMinY, rectangle.getMinPoint().y);
    }
}
