package com.github.romankh3.image.comparison;

// your code
import static org.junit.jupiter.api.Assertions.*;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class setExcludedAreasTest {

    private ImageComparison imageComparison;

    @BeforeEach
    public void setUp() {
        imageComparison = new ImageComparison();
    }

    @Test
    public void testSetExcludedAreas() {
        // Arrange
        List<Rectangle> excludedAreas = new ArrayList<>(Arrays.asList(
                new Rectangle(10, 10, 100, 100),
                new Rectangle(200, 200, 50, 50)
        ));

        // Act
        ImageComparison result = imageComparison.setExcludedAreas(excludedAreas);

        // Assert
        assertNotNull(result);
        assertEquals(excludedAreas, result.getExcludedAreas());
    }
}
