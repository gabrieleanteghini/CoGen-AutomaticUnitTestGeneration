package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class isJumpRejectedTest {

    private ImageComparison imageComparison;

    @BeforeEach
    public void setup() {
        imageComparison = new ImageComparison();
    }

    @Test
    public void testIsJumpRejected_YLessThanZero_ReturnsTrue() {
        int x = 0;
        int y = -1;
        boolean result = imageComparison.isJumpRejected(x, y);
        assertTrue(result);
    }
    
    @Test
    public void testIsJumpRejected_YGreaterThanMatrixLength_ReturnsTrue() {
        int x = 0;
        int y = 10;
        boolean result = imageComparison.isJumpRejected(x, y);
        assertTrue(result);
    }
    
    @Test
    public void testIsJumpRejected_XLessThanZero_ReturnsTrue() {
        int x = -1;
        int y = 5;
        boolean result = imageComparison.isJumpRejected(x, y);
        assertTrue(result);
    }

    @Test
    public void testIsJumpRejected_XGreaterThanRowLength_ReturnsTrue() {
        int x = 10;
        int y = 5;
        boolean result = imageComparison.isJumpRejected(x, y);
        assertTrue(result);
    }
    
    @Test
    public void testIsJumpRejected_NoJumpRejected_ReturnsFalse() {
        int x = 3;
        int y = 5;
        boolean result = imageComparison.isJumpRejected(x, y);
        assertFalse(result);
    }
    
    @Test
    public void testIsJumpRejected_YEqualToMatrixLengthAndXGreaterThanZero_ReturnsFalse() {
        int x = 5;
        int y = 6;
        boolean result = imageComparison.isJumpRejected(x, y);
        assertFalse(result);
    }
    
    @Test
    public void testIsJumpRejected_YGreaterThanZeroAndXEqualToRowLength_ReturnsTrue() {
        int x = 8;
        int y = 2;
        boolean result = imageComparison.isJumpRejected(x, y);
        assertTrue(result);
    }
}
