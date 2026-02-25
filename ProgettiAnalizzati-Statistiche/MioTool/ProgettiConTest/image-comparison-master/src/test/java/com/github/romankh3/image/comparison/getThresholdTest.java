package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getThresholdTest {

    private ImageComparison imageComparison;

    @BeforeEach
    public void setUp() {
        imageComparison = new ImageComparison(null, null, null);
    }

    @Test
    public void testGetThreshold() {
        int expected = 5;
        int actual = imageComparison.getThreshold();
        assertEquals(expected, actual);
    }
}
