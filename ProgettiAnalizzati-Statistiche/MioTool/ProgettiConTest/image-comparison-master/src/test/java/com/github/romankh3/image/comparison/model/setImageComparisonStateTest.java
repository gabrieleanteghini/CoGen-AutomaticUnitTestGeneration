package com.github.romankh3.image.comparison.model;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.image.BufferedImage;

import org.junit.jupiter.api.Test;

public class setImageComparisonStateTest {

    @Test
    public void testSetImageComparisonState() {
        // Create objects for testing
        BufferedImage expected = new BufferedImage(10, 10, BufferedImage.TYPE_INT_ARGB);
        BufferedImage actual = new BufferedImage(10, 10, BufferedImage.TYPE_INT_ARGB);
        ImageComparisonResult result = new ImageComparisonResult()
                .setExpected(expected)
                .setActual(actual);

        // Set the state and verify
        ImageComparisonState state = ImageComparisonState.MATCH;
        result.setImageComparisonState(state);
        assertEquals(state, result.getImageComparisonState());
    }
}
