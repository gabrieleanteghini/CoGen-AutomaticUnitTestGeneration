package com.github.romankh3.image.comparison.model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setActualTest {

    private ImageComparisonResult imageComparisonResult;

    @BeforeEach
    public void setUp() {
        imageComparisonResult = new ImageComparisonResult();
    }

    @Test
    public void testSetActual() {
        BufferedImage actual = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        imageComparisonResult.setActual(actual);
        assertEquals(actual, imageComparisonResult.getActual());
    }

}
