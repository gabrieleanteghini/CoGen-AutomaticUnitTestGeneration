package com.github.romankh3.image.comparison.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import java.util.Collections;
import java.awt.image.BufferedImage;

public class defaultMisMatchResultTest {

    @Test
    public void defaultMisMatchResult_ShouldReturnImageComparisonResultWithMismatchState() {
        BufferedImage expected = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        BufferedImage actual = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        float differencePercent = 5.0f;
        ImageComparisonResult result = ImageComparisonResult.defaultMisMatchResult(expected, actual, differencePercent);
        assertEquals(ImageComparisonState.MISMATCH, result.getImageComparisonState());
    }

    @Test
    public void defaultMisMatchResult_ShouldSetExpectedAndActualImages() {
        BufferedImage expected = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        BufferedImage actual = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        float differencePercent = 5.0f;
        ImageComparisonResult result = ImageComparisonResult.defaultMisMatchResult(expected, actual, differencePercent);
        assertEquals(expected, result.getExpected());
        assertEquals(actual, result.getActual());
    }

    @Test
    public void defaultMisMatchResult_ShouldSetDifferencePercent() {
        BufferedImage expected = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        BufferedImage actual = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        float differencePercent = 5.0f;
        ImageComparisonResult result = ImageComparisonResult.defaultMisMatchResult(expected, actual, differencePercent);
        assertEquals(differencePercent, result.getDifferencePercent());
    }

    @Test
    public void defaultMisMatchResult_ShouldSetResultImageAsActualImage() {
        BufferedImage expected = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        BufferedImage actual = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        float differencePercent = 5.0f;
        ImageComparisonResult result = ImageComparisonResult.defaultMisMatchResult(expected, actual, differencePercent);
        assertEquals(actual, result.getResult());
    }

    @Test
    public void defaultMisMatchResult_ShouldSetImageComparisonStateMismatch() {
        BufferedImage expected = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        BufferedImage actual = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        float differencePercent = 5.0f;
        ImageComparisonResult result = ImageComparisonResult.defaultMisMatchResult(expected, actual, differencePercent);
        assertEquals(ImageComparisonState.MISMATCH, result.getImageComparisonState());
    }

    @Test
    public void defaultMisMatchResult_ShouldNotSetRectangles() {
        BufferedImage expected = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        BufferedImage actual = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        float differencePercent = 5.0f;
        ImageComparisonResult result = ImageComparisonResult.defaultMisMatchResult(expected, actual, differencePercent);
        assertEquals(Collections.emptyList(), result.getRectangles());
    }
}
