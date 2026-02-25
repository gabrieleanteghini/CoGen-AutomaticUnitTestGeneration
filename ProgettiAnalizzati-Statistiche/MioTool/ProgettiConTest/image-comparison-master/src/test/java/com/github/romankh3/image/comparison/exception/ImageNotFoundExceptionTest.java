package com.github.romankh3.image.comparison.exception;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class ImageNotFoundExceptionTest {

    @Test
    void testImageNotFoundWithMessage() {
        String expectedMessage = "Image not found";
        ImageNotFoundException exception = new ImageNotFoundException(expectedMessage);
        assertEquals(expectedMessage, exception.getMessage());
    }

    @Test
    void testImageNotFoundWithEmptyMessage() {
        String expectedMessage = "";
        ImageNotFoundException exception = new ImageNotFoundException(expectedMessage);
        assertEquals(expectedMessage, exception.getMessage());
    }

}
