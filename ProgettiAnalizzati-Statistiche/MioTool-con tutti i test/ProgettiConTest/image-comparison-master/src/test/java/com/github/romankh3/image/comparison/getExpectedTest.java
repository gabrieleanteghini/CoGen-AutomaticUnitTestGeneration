package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.image.BufferedImage;

import org.junit.jupiter.api.*;

public class getExpectedTest {

    private ImageComparison imageComparison;

    @BeforeEach
    public void setUp() {
        imageComparison = new ImageComparison(null, null, null);
    }

    @Test
    public void testGetExpected() {
        BufferedImage expected = imageComparison.getExpected();

        // Add your assertions here
        assertNotNull(expected);
        // Additional assertions if needed
    }
}
