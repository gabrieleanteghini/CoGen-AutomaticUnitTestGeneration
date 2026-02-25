package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.awt.image.BufferedImage;

public class resizeTest {

    @Test
    public void testResize() {
        BufferedImage originalImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        BufferedImage resizedImage = ImageComparisonUtil.resize(originalImage, 50, 50);

        assertNotNull(resizedImage);
        assertEquals(50, resizedImage.getWidth());
        assertEquals(50, resizedImage.getHeight());

        // Additional tests for missing scenarios

        // Test when newW and newH are both larger
        BufferedImage largerImage = ImageComparisonUtil.resize(originalImage, 200, 200);
        assertEquals(200, largerImage.getWidth());
        assertEquals(200, largerImage.getHeight());

        // Test when newW is larger and newH is smaller
        BufferedImage widerImage = ImageComparisonUtil.resize(originalImage, 200, 50);
        assertEquals(200, widerImage.getWidth());
        assertEquals(50, widerImage.getHeight());

        // Test when newW is smaller and newH is larger
        BufferedImage tallerImage = ImageComparisonUtil.resize(originalImage, 50, 200);
        assertEquals(50, tallerImage.getWidth());
        assertEquals(200, tallerImage.getHeight());

        // Test when newW and newH are both smaller
        BufferedImage smallerImage = ImageComparisonUtil.resize(originalImage, 20, 20);
        assertEquals(20, smallerImage.getWidth());
        assertEquals(20, smallerImage.getHeight());
    }
}
