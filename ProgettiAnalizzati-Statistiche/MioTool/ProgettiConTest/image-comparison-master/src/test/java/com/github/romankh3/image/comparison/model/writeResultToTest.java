package com.github.romankh3.image.comparison.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class writeResultToTest {

    @Test
    public void testWriteResultTo() {
        // Create an instance of ImageComparisonResult
        ImageComparisonResult result = new ImageComparisonResult();
        
        // Set up the BufferedImage objects
        BufferedImage expected = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        BufferedImage actual = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        BufferedImage resultImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        result.setExpected(expected)
              .setActual(actual)
              .setResult(resultImage);

        // Create a temporary file for testing
        File tempFile = null;
        try {
            tempFile = File.createTempFile("test", ".txt");
        } catch (IOException e) {
            fail("Failed to create temporary file");
        }

        // Call the writeResultTo method
        result.writeResultTo(tempFile);

        // Assert that the file exists
        assertTrue(tempFile.exists(), "File should exist");

        // Delete the temporary file
        tempFile.delete();
    }

    @Test
    public void testWriteResultToWithNullFile() {
        // Create an instance of ImageComparisonResult
        ImageComparisonResult result = new ImageComparisonResult();
        
        // Set up the BufferedImage objects
        BufferedImage expected = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        BufferedImage actual = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        BufferedImage resultImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        result.setExpected(expected)
              .setActual(actual)
              .setResult(resultImage);

        // Call the writeResultTo method with null file
        assertThrows(NullPointerException.class, () -> result.writeResultTo(null));
    }

}
