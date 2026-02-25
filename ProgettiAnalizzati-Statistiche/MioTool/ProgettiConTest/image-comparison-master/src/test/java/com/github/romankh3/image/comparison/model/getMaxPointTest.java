package com.github.romankh3.image.comparison.model;

import static org.junit.jupiter.api.Assertions.*;
import java.awt.Point;
import org.junit.jupiter.api.Test;

public class getMaxPointTest {

    @Test
    public void testGetMaxPoint() {
        Rectangle rectangle = new Rectangle(0, 0, 10, 10);
        Point expected = new Point(10, 10);
        Point actual = rectangle.getMaxPoint();
        assertEquals(expected, actual);

        Rectangle rectangle2 = new Rectangle(-5, -5, 5, 5);
        Point expected2 = new Point(5, 5);
        Point actual2 = rectangle2.getMaxPoint();
        assertEquals(expected2, actual2);

        Rectangle rectangle3 = new Rectangle(0, 0, 0, 0);
        Point expected3 = new Point(0, 0);
        Point actual3 = rectangle3.getMaxPoint();
        assertEquals(expected3, actual3);

        Rectangle rectangle4 = new Rectangle(0, 0, 10, 0);
        Point expected4 = new Point(10, 0);
        Point actual4 = rectangle4.getMaxPoint();
        assertEquals(expected4, actual4);

        Rectangle rectangle5 = new Rectangle(0, 0, 0, 10);
        Point expected5 = new Point(0, 10);
        Point actual5 = rectangle5.getMaxPoint();
        assertEquals(expected5, actual5);
    }

    // Additional test cases can be added here

}
