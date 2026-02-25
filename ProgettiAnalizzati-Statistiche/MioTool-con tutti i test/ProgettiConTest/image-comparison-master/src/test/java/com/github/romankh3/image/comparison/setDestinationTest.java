package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;

import org.junit.jupiter.api.*;

public class setDestinationTest {

    private ImageComparison imageComparison;

    @BeforeEach
    public void setUp() {
        imageComparison = new ImageComparison(null, null, null);
    }

    @Test
    public void testSetDestination() {
        File expectedDestination = new File("Optional[Optional[path/to/destination]]");
        
        ImageComparison result = imageComparison.setDestination(expectedDestination);
        

        assertEquals(expectedDestination, result.getDestination());
    }
}
