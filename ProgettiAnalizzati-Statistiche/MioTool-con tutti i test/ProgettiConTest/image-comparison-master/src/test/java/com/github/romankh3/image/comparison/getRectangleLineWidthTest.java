package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getRectangleLineWidthTest {
    
    private ImageComparison imageComparison;
    
    @BeforeEach
    public void setUp() {
        imageComparison = new ImageComparison(null, null, null);
    }
    
    @Test
    public void testGetRectangleLineWidth() {
        int expected = 0;
        int actual = imageComparison.getRectangleLineWidth();
        assertEquals(expected, actual);
    }
    
    @Test
    public void testGetRectangleLineWidthDefault() {
        int expected = 0;
        int actual = imageComparison.getRectangleLineWidth();
        assertEquals(expected, actual);
    }

    @Test
    public void testGetRectangleLineWidthAfterSetting() {
        int expected = 2;
        imageComparison.setRectangleLineWidth(expected);
        int actual = imageComparison.getRectangleLineWidth();
        assertEquals(expected, actual);
    }
    
    @Test
    public void testGetRectangleLineWidthNegativeValue() {
        int expected = -1;
        imageComparison.setRectangleLineWidth(expected);
        int actual = imageComparison.getRectangleLineWidth();
        assertEquals(expected, actual);
    }
}
