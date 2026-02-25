package com.github.romankh3.image.comparison.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class sizeTest {

    @Test
    public void testSize() {
        Rectangle rectangle = new Rectangle(2, 2, 6, 4);
        Integer expectedSize = 20;
        Integer actualSize = rectangle.size();
        assertEquals(expectedSize, actualSize);

        rectangle = new Rectangle(0, 0, 0, 0);
        expectedSize = 1;
        actualSize = rectangle.size();
        assertEquals(expectedSize, actualSize);

        rectangle = new Rectangle(-5, -5, 5, 5);
        expectedSize = 121;
        actualSize = rectangle.size();
        assertEquals(expectedSize, actualSize);

        rectangle = new Rectangle(10, 10, 20, 20);
        expectedSize = 121;
        actualSize = rectangle.size();
        assertEquals(expectedSize, actualSize);
    }
}
