package com.github.romankh3.image.comparison;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.awt.*;
import java.util.*;
import java.awt.image.BufferedImage;

public class drawTest {

    @Test
    void testDrawWithEmptyList() {
        Graphics2D graphics = createGraphics2D();
        List<Rectangle> rectangles = new ArrayList<>();
        ImageComparison imageComparison = new ImageComparison();
        imageComparison.draw(graphics, rectangles);
    }

    @Test
    void testDrawWithNonEmptyList() {
        Graphics2D graphics = createGraphics2D();
        List<Rectangle> rectangles = new ArrayList<>();
        rectangles.add(new Rectangle(10, 10, 100, 100));
        rectangles.add(new Rectangle(50, 50, 200, 200));
        ImageComparison imageComparison = new ImageComparison();
        imageComparison.draw(graphics, rectangles);
    }

    @Test
    void testDrawWithNullGraphics() {
        Graphics2D graphics = null;
        List<Rectangle> rectangles = new ArrayList<>();
        rectangles.add(new Rectangle(10, 10, 100, 100));
        ImageComparison imageComparison = new ImageComparison();
        assertThrows(NullPointerException.class, () -> imageComparison.draw(graphics, rectangles));
    }

    @Test
    void testDrawWithNullRectangles() {
        Graphics2D graphics = createGraphics2D();
        List<Rectangle> rectangles = null;
        ImageComparison imageComparison = new ImageComparison();
        assertThrows(NullPointerException.class, () -> imageComparison.draw(graphics, rectangles));
    }

    @Test
    void testDrawWithInvalidRectangles() {
        Graphics2D graphics = createGraphics2D();
        List<Rectangle> rectangles = new ArrayList<>();
        rectangles.add(new Rectangle(-10, 10, 100, 100));
        ImageComparison imageComparison = new ImageComparison();
        assertThrows(IllegalArgumentException.class, () -> imageComparison.draw(graphics, rectangles));
    }

    private Graphics2D createGraphics2D() {
        return new BufferedImage(200, 200, BufferedImage.TYPE_INT_ARGB).createGraphics();
    }
}
