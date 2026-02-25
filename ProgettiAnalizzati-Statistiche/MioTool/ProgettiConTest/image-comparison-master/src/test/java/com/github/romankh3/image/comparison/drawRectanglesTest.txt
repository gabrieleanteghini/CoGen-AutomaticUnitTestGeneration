package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

public class drawRectanglesTest {

    private ImageComparison imageComparison;

    @BeforeEach
    void setUp() {
        imageComparison = new ImageComparison();
    }

    @Test
    void testDrawRectangles_WithEmptyList() {
        List<Rectangle> rectangles = new ArrayList<>();
        BufferedImage actual = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);

        BufferedImage resultImage = imageComparison.drawRectangles(rectangles);

        assertEquals(actual.getWidth(), resultImage.getWidth());
        assertEquals(actual.getHeight(), resultImage.getHeight());
    }

    @Test
    void testDrawRectangles_WithNonEmptyList() {
        List<Rectangle> rectangles = new ArrayList<>();
        Rectangle rectangle1 = new Rectangle(10, 10, 20, 20);
        Rectangle rectangle2 = new Rectangle(30, 30, 40, 40);
        rectangles.add(rectangle1);
        rectangles.add(rectangle2);

        BufferedImage actual = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);

        BufferedImage resultImage = imageComparison.drawRectangles(rectangles);

        assertEquals(actual.getWidth(), resultImage.getWidth());
        assertEquals(actual.getHeight(), resultImage.getHeight());

        Graphics2D graphics2D = resultImage.createGraphics();
        graphics2D.setColor(Color.RED);
        graphics2D.drawRect(rectangle1.x, rectangle1.y, rectangle1.width, rectangle1.height);
        graphics2D.drawRect(rectangle2.x, rectangle2.y, rectangle2.width, rectangle2.height);

        assertTrue(ImageComparisonUtil.bufferedImagesEqual(actual, resultImage));
        graphics2D.dispose();
    }

    @Test
    void testDrawRectangles_WithNullList() {
        List<Rectangle> rectangles = null;
        BufferedImage actual = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);

        BufferedImage resultImage = imageComparison.drawRectangles(rectangles);

        assertEquals(actual.getWidth(), resultImage.getWidth());
        assertEquals(actual.getHeight(), resultImage.getHeight());
    }

    @Test
    void testDrawRectangles_WithZeroWidthAndHeightRectangles() {
        List<Rectangle> rectangles = new ArrayList<>();
        Rectangle rectangle1 = new Rectangle(10, 10, 0, 20);
        Rectangle rectangle2 = new Rectangle(30, 30, 40, 0);
        rectangles.add(rectangle1);
        rectangles.add(rectangle2);

        BufferedImage actual = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);

        BufferedImage resultImage = imageComparison.drawRectangles(rectangles);

        assertEquals(actual.getWidth(), resultImage.getWidth());
        assertEquals(actual.getHeight(), resultImage.getHeight());

        Graphics2D graphics2D = resultImage.createGraphics();
        graphics2D.setColor(Color.RED);
        graphics2D.drawRect(rectangle1.x, rectangle1.y, rectangle1.width, rectangle1.height);
        graphics2D.drawRect(rectangle2.x, rectangle2.y, rectangle2.width, rectangle2.height);

        assertTrue(ImageComparisonUtil.bufferedImagesEqual(actual, resultImage));
        graphics2D.dispose();
    }

}
