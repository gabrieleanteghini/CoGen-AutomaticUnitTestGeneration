package com.github.romankh3.image.comparison.exception;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class ImageComparisonExceptionTest {

    @Test
    public void testImageComparisonExceptionWithMessageAndCause() {
        String message = "Test Message";
        Throwable cause = new Throwable("Test Cause");
        
        ImageComparisonException exception = new ImageComparisonException(message, cause);
        
        assertEquals(message, exception.getMessage());
        assertEquals(cause, exception.getCause());
    }
}
