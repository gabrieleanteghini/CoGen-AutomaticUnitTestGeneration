package com.github.romankh3.image.comparison.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class getExpectedTest {

    private ImageComparisonResult imageComparisonResult;

    @BeforeEach
    void setUp() {
        // create instance of ImageComparisonResult
        imageComparisonResult = new ImageComparisonResult();
    }

    @Test
    void getExpected_ShouldReturnExpectedValue() {
        // set expected value
        BufferedImage expected = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        imageComparisonResult.setExpected(expected);

        // assert expected value
        assertEquals(expected, imageComparisonResult.getExpected());
    }
}
