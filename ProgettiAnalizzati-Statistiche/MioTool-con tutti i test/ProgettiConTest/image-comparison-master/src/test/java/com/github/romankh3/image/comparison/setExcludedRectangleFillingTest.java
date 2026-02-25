package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setExcludedRectangleFillingTest {

    private ImageComparison imageComparison;

    @BeforeEach
    public void setUp() {
        imageComparison = new ImageComparison(null, null, null);
    }

    @Test
    public void testSetExcludedRectangleFilling_withFillRectanglesAndPercentOpacity() {
        boolean fillRectangles = true;
        double percentOpacity = 0.5;

        ImageComparison result = imageComparison.setExcludedRectangleFilling(fillRectangles, percentOpacity);

        assertEquals(fillRectangles, result.isFillExcludedRectangles());
        assertEquals(percentOpacity, result.getPercentOpacityExcludedRectangles());
    }

    @Test
    public void testSetExcludedRectangleFilling_withZeroPercentOpacity() {
        boolean fillRectangles = true;
        double percentOpacity = 0.0;

        ImageComparison result = imageComparison.setExcludedRectangleFilling(fillRectangles, percentOpacity);

        assertEquals(fillRectangles, result.isFillExcludedRectangles());
        assertEquals(percentOpacity, result.getPercentOpacityExcludedRectangles());
    }

    @Test
    public void testSetExcludedRectangleFilling_withNegativePercentOpacity() {
        boolean fillRectangles = true;
        double percentOpacity = -0.5;

        ImageComparison result = imageComparison.setExcludedRectangleFilling(fillRectangles, percentOpacity);

        assertEquals(fillRectangles, result.isFillExcludedRectangles());
        assertEquals(percentOpacity, result.getPercentOpacityExcludedRectangles());
    }

    @Test
    public void testSetExcludedRectangleFilling_withFalseFillRectangles() {
        boolean fillRectangles = false;
        double percentOpacity = 0.3;

        ImageComparison result = imageComparison.setExcludedRectangleFilling(fillRectangles, percentOpacity);

        assertEquals(fillRectangles, result.isFillExcludedRectangles());
        assertEquals(percentOpacity, result.getPercentOpacityExcludedRectangles());
    }
}
