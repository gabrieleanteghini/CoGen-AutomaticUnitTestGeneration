package com.github.romankh3.image.comparison.model;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.image.BufferedImage;
import java.util.Arrays;

import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class defaultMatchResultTest {

    @Test
    public void testDefaultMatchResult() {
        BufferedImage expected = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        BufferedImage actual = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);

        ImageComparisonResult result = ImageComparisonResult.defaultMatchResult(expected, actual);

        assertEquals(ImageComparisonState.MATCH, result.getImageComparisonState());
        assertEquals(expected, result.getExpected());
        assertEquals(actual, result.getActual());
        assertEquals(actual, result.getResult());
        assertTrue(result.getRectangles().isEmpty());
    }

    @Test
    public void testWriteResultTo() {
        BufferedImage expected = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        BufferedImage actual = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        BufferedImage resultImage = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        ImageComparisonResult result = ImageComparisonResult.defaultMatchResult(expected, actual);
        result.setResult(resultImage);

        File tempFile;
        try {
            tempFile = File.createTempFile("result", ".png");
        } catch (IOException e) {
            fail("Failed to create temporary file.");
            return;
        }

        result.writeResultTo(tempFile);

        assertTrue(tempFile.exists());

        BufferedImage writtenImage;
        try {
            writtenImage = ImageIO.read(tempFile);
        } catch (IOException e) {
            fail("Failed to read the temporary file.");
            return;
        }
        assertEquals(resultImage, writtenImage);

        tempFile.delete();
    }

    @Test
    public void testDefaultMatchResultWithRectangles() {
        BufferedImage expected = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        BufferedImage actual = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        Rectangle rectangle1 = new Rectangle(2, 2, 6, 6);
        Rectangle rectangle2 = new Rectangle(4, 4, 2, 2);
        ImageComparisonResult result = ImageComparisonResult.defaultMatchResult(expected, actual);
        result.setRectangles(Arrays.asList(rectangle1, rectangle2));

        assertEquals(ImageComparisonState.MATCH, result.getImageComparisonState());
        assertEquals(expected, result.getExpected());
        assertEquals(actual, result.getActual());
        assertEquals(actual, result.getResult());
        assertEquals(Arrays.asList(rectangle1, rectangle2), result.getRectangles());
    }

    @Test
    public void testDefaultMatchResultWithDifferencePercent() {
        BufferedImage expected = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        BufferedImage actual = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        ImageComparisonResult result = ImageComparisonResult.defaultMatchResult(expected, actual);
        float differencePercent = 10.5f;
        result.setDifferencePercent(differencePercent);

        assertEquals(ImageComparisonState.MATCH, result.getImageComparisonState());
        assertEquals(expected, result.getExpected());
        assertEquals(actual, result.getActual());
        assertEquals(actual, result.getResult());
        assertTrue(result.getRectangles().isEmpty());
        assertEquals(differencePercent, result.getDifferencePercent());
    }
}
