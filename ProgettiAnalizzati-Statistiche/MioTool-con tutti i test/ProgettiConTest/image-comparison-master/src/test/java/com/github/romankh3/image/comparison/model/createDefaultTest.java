package com.github.romankh3.image.comparison.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class createDefaultTest {

    @Test
    public void testCreateDefault() {
        Rectangle rectangle = Rectangle.createDefault();
        assertNotNull(rectangle);
        assertEquals(Integer.MIN_VALUE, rectangle.getMinPoint().x);
        assertEquals(Integer.MIN_VALUE, rectangle.getMinPoint().y);
        assertEquals(Integer.MAX_VALUE, rectangle.getMaxPoint().x);
        assertEquals(Integer.MAX_VALUE, rectangle.getMaxPoint().y);
    }

    @Test
    public void testCreateDefaultXValues() {
        Rectangle rectangle = Rectangle.createDefault();
        assertNotNull(rectangle);
        assertEquals(Integer.MIN_VALUE, rectangle.getMinPoint().x);
        assertEquals(0, rectangle.getMinPoint().y);
        assertEquals(Integer.MAX_VALUE, rectangle.getMaxPoint().x);
        assertEquals(0, rectangle.getMaxPoint().y);
    }

    @Test
    public void testCreateDefaultYValues() {
        Rectangle rectangle = Rectangle.createDefault();
        assertNotNull(rectangle);
        assertEquals(0, rectangle.getMinPoint().x);
        assertEquals(Integer.MIN_VALUE, rectangle.getMinPoint().y);
        assertEquals(0, rectangle.getMaxPoint().x);
        assertEquals(Integer.MAX_VALUE, rectangle.getMaxPoint().y);
    }

    @Test
    public void testCreateDefaultMaxValue() {
        Rectangle rectangle = Rectangle.createDefault();
        assertNotNull(rectangle);
        assertEquals(Integer.MAX_VALUE, rectangle.getMaxPoint().x);
        assertEquals(Integer.MAX_VALUE, rectangle.getMaxPoint().y);
    }
}
