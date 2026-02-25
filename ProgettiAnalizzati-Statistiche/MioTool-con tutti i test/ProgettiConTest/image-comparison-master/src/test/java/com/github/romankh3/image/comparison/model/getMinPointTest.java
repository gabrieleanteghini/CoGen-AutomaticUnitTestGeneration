package com.github.romankh3.image.comparison.model;
import java.awt.Point;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getMinPointTest {
    
    @Test
    public void testGetMinPoint() {
        Rectangle rectangle = new Rectangle(0, 0, 10, 10);
        Point expectedMinPoint = new Point(0, 0);
        
        Point actualMinPoint = rectangle.getMinPoint();
        
        assertEquals(expectedMinPoint, actualMinPoint);
    }
    
    @Test
    public void testGetMinPointWithNegativeCoordinates() {
        Rectangle rectangle = new Rectangle(-5, -5, 5, 5);
        Point expectedMinPoint = new Point(-5, -5);
        
        Point actualMinPoint = rectangle.getMinPoint();
        
        assertEquals(expectedMinPoint, actualMinPoint);
    }
    
    @Test
    public void testGetMinPointWithDifferentCoordinates() {
        Rectangle rectangle = new Rectangle(-10, -10, 20, 30);
        Point expectedMinPoint = new Point(-10, -10);
        
        Point actualMinPoint = rectangle.getMinPoint();
        
        assertEquals(expectedMinPoint, actualMinPoint);
    }
    
    @Test
    public void testGetMinPointWithZeroSizeRectangle() {
        Rectangle rectangle = new Rectangle(0, 0, 0, 0);
        Point expectedMinPoint = new Point(0, 0);
        
        Point actualMinPoint = rectangle.getMinPoint();
        
        assertEquals(expectedMinPoint, actualMinPoint);
    }
    
    @Test
    public void testGetMinPointWithMaxPointXEqualToMinPointX() {
        Rectangle rectangle = new Rectangle(5, 0, 5, 10);
        Point expectedMinPoint = new Point(5, 0);
        
        Point actualMinPoint = rectangle.getMinPoint();
        
        assertEquals(expectedMinPoint, actualMinPoint);
    }
    
    @Test
    public void testGetMinPointWithMaxPointYEqualToMinPointY() {
        Rectangle rectangle = new Rectangle(0, 5, 10, 5);
        Point expectedMinPoint = new Point(0, 5);
        
        Point actualMinPoint = rectangle.getMinPoint();
        
        assertEquals(expectedMinPoint, actualMinPoint);
    }
}
