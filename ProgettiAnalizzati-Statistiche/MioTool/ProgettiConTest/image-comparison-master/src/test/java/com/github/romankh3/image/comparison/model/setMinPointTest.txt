package com.github.romankh3.image.comparison.model;
import static org.junit.jupiter.api.Assertions.*;
import java.awt.Point;
import org.junit.jupiter.*;
import org.junit.jupiter.api.Test;;
public class setMinPointTest {

@Test
public void testSetMinPoint() {
    // Test with valid minPoint
    Point validMinPoint = new Point(2, 2);
    rectangle.setMinPoint(validMinPoint);
    assertEquals(validMinPoint, rectangle.getMinPoint());

    // Test with null minPoint
    assertThrows(NullPointerException.class, () -> rectangle.setMinPoint(null));

    // Test when minPoint has greater x value than maxPoint
    Point invalidMinPoint1 = new Point(6, 2);
    assertThrows(IllegalArgumentException.class, () -> rectangle.setMinPoint(invalidMinPoint1));

    // Test when minPoint has greater y value than maxPoint
    Point invalidMinPoint2 = new Point(3, 6);
    assertThrows(IllegalArgumentException.class, () -> rectangle.setMinPoint(invalidMinPoint2));

    // Test when minPoint has smaller y value than maxPoint
    Point invalidMinPoint3 = new Point(2, 4);
    assertThrows(IllegalArgumentException.class, () -> rectangle.setMinPoint(invalidMinPoint3));

    // Test when minPoint has smaller x value than maxPoint
    Point invalidMinPoint4 = new Point(4, 2);
    assertThrows(IllegalArgumentException.class, () -> rectangle.setMinPoint(invalidMinPoint4));

    // Test when minPoint has negative x value
    Point invalidMinPoint5 = new Point(-1, 2);
    assertThrows(IllegalArgumentException.class, () -> rectangle.setMinPoint(invalidMinPoint5));

    // Test when minPoint has negative y value
    Point invalidMinPoint6 = new Point(2, -1);
    assertThrows(IllegalArgumentException.class, () -> rectangle.setMinPoint(invalidMinPoint6));

    // Test when minPoint has the same values as maxPoint
    Point invalidMinPoint7 = new Point(5, 5);
    assertThrows(IllegalArgumentException.class, () -> rectangle.setMinPoint(invalidMinPoint7));
}
}