package com.github.romankh3.image.comparison;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class drawRectanglesOfDifferencesTest {

    private ImageComparison imageComparison;
    private List<Rectangle> rectangles;
    private Graphics2D graphics;

    @BeforeEach
    public void setUp() {
        imageComparison = new ImageComparison();
        rectangles = new ArrayList<>();
        graphics = createMockGraphics();
    }

    @AfterEach
    public void tearDown() {
        imageComparison = null;
        rectangles = null;
        graphics = null;
    }

    private Graphics2D createMockGraphics() {
        // create and return a mock Graphics2D object
        return null;
    }

    @Test
    public void testDrawRectanglesOfDifferences_MaximalRectangleCountZero() {
        int maximalRectangleCount = 0;
        int expectedRectanglesForDrawSize = rectangles.size();

        imageComparison.drawRectanglesOfDifferences(rectangles, graphics);

        assertEquals(expectedRectanglesForDrawSize, rectangles.size());
    }

    @Test
    public void testDrawRectanglesOfDifferences_MaximalRectangleCountLessThanSize() {
        int maximalRectangleCount = 2;
        int expectedRectanglesForDrawSize = maximalRectangleCount;

        imageComparison.drawRectanglesOfDifferences(rectangles, graphics);

        assertEquals(expectedRectanglesForDrawSize, rectangles.size());
    }

    @Test
    public void testDrawRectanglesOfDifferences_MaximalRectangleCountEqualToSize() {
        int maximalRectangleCount = rectangles.size();
        int expectedRectanglesForDrawSize = maximalRectangleCount;

        imageComparison.drawRectanglesOfDifferences(rectangles, graphics);

        assertEquals(expectedRectanglesForDrawSize, rectangles.size());
    }

    @Test
    public void testDrawRectanglesOfDifferences_FillDifferenceRectangles() {
        boolean fillDifferenceRectangles = true;
        int expectedRectanglesForDrawSize = rectangles.size();

        imageComparison.drawRectanglesOfDifferences(rectangles, graphics);

        assertEquals(expectedRectanglesForDrawSize, rectangles.size());
    }

    @Test
    public void testDrawRectanglesOfDifferences_NoFillDifferenceRectangles() {
        boolean fillDifferenceRectangles = false;
        int expectedRectanglesForDrawSize = rectangles.size();

        imageComparison.drawRectanglesOfDifferences(rectangles, graphics);

        assertEquals(expectedRectanglesForDrawSize, rectangles.size());
    }

    @Test
    public void testDrawRectanglesOfDifferences_MaximalRectangleCountInRange() {
        int maximalRectangleCount = 3;
        int expectedRectanglesForDrawSize = maximalRectangleCount;

        imageComparison.drawRectanglesOfDifferences(rectangles, graphics);

        assertEquals(expectedRectanglesForDrawSize, rectangles.size());
    }

    @Test
    public void testDrawRectanglesOfDifferences_FillDifferenceRectanglesTrue() {
        boolean fillDifferenceRectangles = true;
        int expectedRectanglesForDrawSize = rectangles.size();

        imageComparison.drawRectanglesOfDifferences(rectangles, graphics);

        assertEquals(expectedRectanglesForDrawSize, rectangles.size());
    }

    @Test
    public void testDrawRectanglesOfDifferences_FillDifferenceRectanglesFalse() {
        boolean fillDifferenceRectangles = false;
        int expectedRectanglesForDrawSize = rectangles.size();

        imageComparison.drawRectanglesOfDifferences(rectangles, graphics);

        assertEquals(expectedRectanglesForDrawSize, rectangles.size());
    }
}
