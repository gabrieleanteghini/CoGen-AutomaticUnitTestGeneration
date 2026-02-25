package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.awt.image.BufferedImage;

public class getDifferencePercentTest {

    @Test
    public void testGetDifferencePercent() {
        // Test case 1: Images are the same
        BufferedImage img1 = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        BufferedImage img2 = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        float result1 = ImageComparisonUtil.getDifferencePercent(img1, img2);
        assertEquals(0.0f, result1, 0.001f);

        // Test case 2: Images are completely different
        BufferedImage img3 = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        BufferedImage img4 = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        img4.setRGB(0, 0, 12345678); // Change pixel value to make images different
        float result2 = ImageComparisonUtil.getDifferencePercent(img3, img4);
        assertEquals(100.0f, result2, 0.001f);

        // Test case 3: Images have some differences
        BufferedImage img5 = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        BufferedImage img6 = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        img6.setRGB(0, 0, 12345678); // Change pixel value to introduce difference
        float result3 = ImageComparisonUtil.getDifferencePercent(img5, img6);
        assertTrue(result3 > 0.0f && result3 < 100.0f);

        // Test case 4: Image sizes are different
        BufferedImage img7 = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        BufferedImage img8 = new BufferedImage(5, 5, BufferedImage.TYPE_INT_RGB);
        assertThrows(IllegalArgumentException.class, () -> {
            ImageComparisonUtil.getDifferencePercent(img7, img8);
        });

        // Test case 5: Images have different RGB values
        BufferedImage img9 = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        BufferedImage img10 = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        img10.setRGB(0, 0, 87654321); // Change pixel value to introduce difference
        float result5 = ImageComparisonUtil.getDifferencePercent(img9, img10);
        assertTrue(result5 > 0.0f && result5 < 100.0f);
    }
}
