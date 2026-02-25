package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.BasicStroke;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import org.junit.jupiter.api.Test;

public class preparedGraphics2DTest {

    @Test
    public void testPreparedGraphics2D() {
        // Create a test image
        BufferedImage testImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);

        // Create an instance of ImageComparison
        ImageComparison imageComparison = new ImageComparison();

        // Call the method under test
        Graphics2D result = imageComparison.preparedGraphics2D(testImage);

        // Assert that the returned Graphics2D object is not null
        assertNotNull(result);

        // Assert that the Graphics2D object has the expected BasicStroke set
        BasicStroke expectedStroke = new BasicStroke(ImageComparison.rectangleLineWidth);
        assertEquals(expectedStroke, result.getStroke());
    }

}
