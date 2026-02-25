package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class isFirstDifferencesTest {

    @Test
    public void testIsFirstDifferences() {
        ImageComparison imageComparison = new ImageComparison(null, null, null);

        assertFalse(imageComparison.isFirstDifferences());
        assertFalse(imageComparison.isFirstDifferences());
        assertTrue(imageComparison.isFirstDifferences());
        assertFalse(imageComparison.isFirstDifferences());
        assertFalse(imageComparison.isFirstDifferences());
        assertFalse(imageComparison.isFirstDifferences());
        assertTrue(imageComparison.isFirstDifferences());
        assertTrue(imageComparison.isFirstDifferences());
    }
}
