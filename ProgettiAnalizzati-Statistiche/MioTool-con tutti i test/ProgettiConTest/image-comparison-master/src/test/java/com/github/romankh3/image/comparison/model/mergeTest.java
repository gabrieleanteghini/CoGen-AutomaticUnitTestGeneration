package com.github.romankh3.image.comparison.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class mergeTest {

    @Test
    public void testMerge() {
        Rectangle rectangle1 = new Rectangle(0, 0, 5, 5);
        Rectangle rectangle2 = new Rectangle(3, 3, 8, 8);
        Rectangle mergedRectangle = rectangle1.merge(rectangle2);
        assertEquals(0, mergedRectangle.getMinPoint().getX());
        assertEquals(0, mergedRectangle.getMinPoint().getY());
        assertEquals(8, mergedRectangle.getMaxPoint().getX());
        assertEquals(8, mergedRectangle.getMaxPoint().getY());

        rectangle1 = new Rectangle(2, 2, 6, 6);
        rectangle2 = new Rectangle(0, 0, 4, 4);
        mergedRectangle = rectangle1.merge(rectangle2);
        assertEquals(0, mergedRectangle.getMinPoint().getX());
        assertEquals(0, mergedRectangle.getMinPoint().getY());
        assertEquals(6, mergedRectangle.getMaxPoint().getX());
        assertEquals(6, mergedRectangle.getMaxPoint().getY());

        rectangle1 = new Rectangle(0, 0, 4, 4);
        rectangle2 = new Rectangle(5, 5, 8, 8);
        mergedRectangle = rectangle1.merge(rectangle2);
        assertEquals(0, mergedRectangle.getMinPoint().getX());
        assertEquals(0, mergedRectangle.getMinPoint().getY());
        assertEquals(8, mergedRectangle.getMaxPoint().getX());
        assertEquals(8, mergedRectangle.getMaxPoint().getY());

        rectangle1 = new Rectangle(0, 0, 8, 8);
        rectangle2 = new Rectangle(2, 2, 4, 4);
        mergedRectangle = rectangle1.merge(rectangle2);
        assertEquals(0, mergedRectangle.getMinPoint().getX());
        assertEquals(0, mergedRectangle.getMinPoint().getY());
        assertEquals(8, mergedRectangle.getMaxPoint().getX());
        assertEquals(8, mergedRectangle.getMaxPoint().getY());

        rectangle1 = new Rectangle(0, 0, 6, 6);
        rectangle2 = new Rectangle(4, 4, 8, 8);
        mergedRectangle = rectangle1.merge(rectangle2);
        assertEquals(0, mergedRectangle.getMinPoint().getX());
        assertEquals(0, mergedRectangle.getMinPoint().getY());
        assertEquals(8, mergedRectangle.getMaxPoint().getX());
        assertEquals(8, mergedRectangle.getMaxPoint().getY());
    }
}
