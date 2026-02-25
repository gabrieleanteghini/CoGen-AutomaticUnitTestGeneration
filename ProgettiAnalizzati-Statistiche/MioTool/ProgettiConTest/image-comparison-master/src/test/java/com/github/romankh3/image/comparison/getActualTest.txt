package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.awt.image.BufferedImage;

public class getActualTest {

    private ImageComparison imageComparison;

    @BeforeEach
    public void setUp() {
        imageComparison = new ImageComparison(null, null, null);
    }

    @Test
    public void testGetActual() {
        BufferedImage actual = imageComparison.getActual();
        assertNotNull(actual);
        // Add additional assertions if needed
    }
}
