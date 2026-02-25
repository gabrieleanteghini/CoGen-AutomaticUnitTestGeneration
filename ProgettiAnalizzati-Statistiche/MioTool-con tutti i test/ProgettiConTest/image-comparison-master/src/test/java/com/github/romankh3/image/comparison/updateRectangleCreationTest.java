package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Point;

import org.junit.jupiter.api.*;

import com.github.romankh3.image.comparison.model.Rectangle;

public class updateRectangleCreationTest {

    private ImageComparison imageComparison;
    private Rectangle rectangle;

    @BeforeEach
    public void setUp() {
        imageComparison = new ImageComparison(null, null, null);
        rectangle = new Rectangle(new Point(0, 0), new Point(0, 0));
    }

    @Test
    public void testUpdateRectangleCreation_MinPointXGreaterThanX() {
        int x = 5;
        int y = 3;
        rectangle.getMinPoint().setX(10);
        imageComparison.updateRectangleCreation(rectangle, x, y);
        assertEquals(x, rectangle.getMinPoint().getX());
    }

    @Test
    public void testUpdateRectangleCreation_MinPointXLessThanX() {
        int x = 2;
        int y = 3;
        rectangle.getMinPoint().setX(1);
        imageComparison.updateRectangleCreation(rectangle, x, y);
        assertEquals(1, rectangle.getMinPoint().getX());
    }

    @Test
    public void testUpdateRectangleCreation_MaxPointXLessThanX() {
        int x = 5;
        int y = 3;
        rectangle.getMaxPoint().setX(2);
        imageComparison.updateRectangleCreation(rectangle, x, y);
        assertEquals(x, rectangle.getMaxPoint().getX());
    }

    @Test
    public void testUpdateRectangleCreation_MaxPointXGreaterThanX() {
        int x = 2;
        int y = 3;
        rectangle.getMaxPoint().setX(10);
        imageComparison.updateRectangleCreation(rectangle, x, y);
        assertEquals(10, rectangle.getMaxPoint().getX());
    }

    @Test
    public void testUpdateRectangleCreation_MinPointYGreaterThanY() {
        int x = 2;
        int y = 5;
        rectangle.getMinPoint().setY(10);
        imageComparison.updateRectangleCreation(rectangle, x, y);
        assertEquals(y, rectangle.getMinPoint().getY());
    }

    @Test
    public void testUpdateRectangleCreation_MinPointYLessThanY() {
        int x = 2;
        int y = 3;
        rectangle.getMinPoint().setY(1);
        imageComparison.updateRectangleCreation(rectangle, x, y);
        assertEquals(1, rectangle.getMinPoint().getY());
    }

    @Test
    public void testUpdateRectangleCreation_MaxPointYLessThanY() {
        int x = 2;
        int y = 5;
        rectangle.getMaxPoint().setY(2);
        imageComparison.updateRectangleCreation(rectangle, x, y);
        assertEquals(y, rectangle.getMaxPoint().getY());
    }

    @Test
    public void testUpdateRectangleCreation_MaxPointYGreaterThanY() {
        int x = 2;
        int y = 3;
        rectangle.getMaxPoint().setY(10);
        imageComparison.updateRectangleCreation(rectangle, x, y);
        assertEquals(10, rectangle.getMaxPoint().getY());
    }

    @Test
    public void testUpdateRectangleCreation_XEqualToMinPointX() {
        int x = 2;
        int y = 3;
        rectangle.getMinPoint().setX(x);
        imageComparison.updateRectangleCreation(rectangle, x, y);
        assertEquals(x, rectangle.getMinPoint().getX());
    }

    @Test
    public void testUpdateRectangleCreation_XEqualToMaxPointX() {
        int x = 2;
        int y = 3;
        rectangle.getMaxPoint().setX(x);
        imageComparison.updateRectangleCreation(rectangle, x, y);
        assertEquals(x, rectangle.getMaxPoint().getX());
    }

    @Test
    public void testUpdateRectangleCreation_YEqualToMinPointY() {
        int x = 2;
        int y = 3;
        rectangle.getMinPoint().setY(y);
        imageComparison.updateRectangleCreation(rectangle, x, y);
        assertEquals(y, rectangle.getMinPoint().getY());
    }

    @Test
    public void testUpdateRectangleCreation_YEqualToMaxPointY() {
        int x = 2;
        int y = 3;
        rectangle.getMaxPoint().setY(y);
        imageComparison.updateRectangleCreation(rectangle, x, y);
        assertEquals(y, rectangle.getMaxPoint().getY());
    }
}
