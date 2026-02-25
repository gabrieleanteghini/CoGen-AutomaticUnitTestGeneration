package com.github.romankh3.image.comparison;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

public class compareImagesTest {

    private ImageComparison imageComparison;

    @BeforeEach
    public void setUp() {
        imageComparison = new ImageComparison();
    }

    @Test
    public void testSameSizeImages() {
        BufferedImage expected = createImageWithSize(100, 100);
        BufferedImage actual = createImageWithSize(100, 100);

        when(imageComparison.isImageSizesNotEqual(expected, actual)).thenReturn(false);
        when(imageComparison.populateRectangles()).thenReturn(new ArrayList<>());
        when(imageComparison.drawRectangles(anyList())).thenReturn(createImageWithSize(100, 100));

        ImageComparisonResult result = imageComparison.compareImages();

        assertNull(result.getResult());
        assertEquals(expected, result.getExpected());
        assertEquals(actual, result.getActual());
        assertEquals(0, result.getDifferencePercent());
        assertEquals(0, result.getRectangles().size());
    }

    @Test
    public void testDifferentSizeImages() {
        BufferedImage expected = createImageWithSize(100, 100);
        BufferedImage actual = createImageWithSize(200, 200);

        when(imageComparison.isImageSizesNotEqual(expected, actual)).thenReturn(true);
        when(imageComparison.resize(actual, expected.getWidth(), expected.getHeight()))
            .thenReturn(createImageWithSize(100, 100));
        when(imageComparison.getDifferencePercent(any(BufferedImage.class), eq(expected))).thenReturn(10);

        ImageComparisonResult result = imageComparison.compareImages();

        assertNull(result.getResult());
        assertEquals(expected, result.getExpected());
        assertEquals(actual, result.getActual());
        assertEquals(10, result.getDifferencePercent());
        assertEquals(0, result.getRectangles().size());
    }

    @Test
    public void testEmptyRectanglesList() {
        BufferedImage expected = createImageWithSize(100, 100);
        BufferedImage actual = createImageWithSize(100, 100);

        when(imageComparison.isImageSizesNotEqual(expected, actual)).thenReturn(false);
        when(imageComparison.populateRectangles()).thenReturn(new ArrayList<>());
        when(imageComparison.drawRectangles(anyList())).thenReturn(createImageWithSize(100, 100));

        ImageComparisonResult result = imageComparison.compareImages();

        assertNotNull(result.getResult());
        assertEquals(expected, result.getExpected());
        assertEquals(actual, result.getActual());
        assertEquals(0, result.getDifferencePercent());
        assertEquals(0, result.getRectangles().size());
    }

    @Test
    public void testNonEmptyRectanglesList() {
        BufferedImage expected = createImageWithSize(100, 100);
        BufferedImage actual = createImageWithSize(100, 100);

        List<Rectangle> rectangles = new ArrayList<>();
        rectangles.add(new Rectangle(0, 0, 20, 20));

        when(imageComparison.isImageSizesNotEqual(expected, actual)).thenReturn(false);
        when(imageComparison.populateRectangles()).thenReturn(rectangles);
        when(imageComparison.drawRectangles(eq(rectangles))).thenReturn(createImageWithSize(100, 100));

        ImageComparisonResult result = imageComparison.compareImages();

        assertNotNull(result.getResult());
        assertEquals(expected, result.getExpected());
        assertEquals(actual, result.getActual());
        assertEquals(0, result.getDifferencePercent());
        assertEquals(rectangles, result.getRectangles());
    }

    @Test
    public void testNonEmptyRectanglesListWithDifferentSizeImages() {
        BufferedImage expected = createImageWithSize(100, 100);
        BufferedImage actual = createImageWithSize(200, 200);

        List<Rectangle> rectangles = new ArrayList<>();
        rectangles.add(new Rectangle(0, 0, 20, 20));

        when(imageComparison.isImageSizesNotEqual(expected, actual)).thenReturn(true);
        when(imageComparison.resize(actual, expected.getWidth(), expected.getHeight()))
            .thenReturn(createImageWithSize(100, 100));
        when(imageComparison.getDifferencePercent(any(BufferedImage.class), eq(expected))).thenReturn(10);
        when(imageComparison.populateRectangles()).thenReturn(rectangles);
        when(imageComparison.drawRectangles(eq(rectangles))).thenReturn(createImageWithSize(100, 100));

        ImageComparisonResult result = imageComparison.compareImages();

        assertNotNull(result.getResult());
        assertEquals(expected, result.getExpected());
        assertEquals(actual, result.getActual());
        assertEquals(10, result.getDifferencePercent());
        assertEquals(rectangles, result.getRectangles());
    }

    @Test
    public void testMatchResultWithExcludedRectangles() {
        BufferedImage expected = createImageWithSize(100, 100);
        BufferedImage actual = createImageWithSize(100, 100);

        when(imageComparison.isImageSizesNotEqual(expected, actual)).thenReturn(false);
        when(imageComparison.populateRectangles()).thenReturn(new ArrayList<>());
        when(imageComparison.drawRectangles(anyList())).thenReturn(createImageWithSize(100, 100));

        imageComparison.setDrawExcludedRectangles(true);

        ImageComparisonResult result = imageComparison.compareImages();

        assertNotNull(result.getResult());
        assertEquals(expected, result.getExpected());
        assertEquals(actual, result.getActual());
        assertEquals(0, result.getDifferencePercent());
        assertEquals(0, result.getRectangles().size());
    }

    private BufferedImage createImageWithSize(int width, int height) {
        return new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
    }

}
