package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class emptyListTest {

    @Test
    public void testReturnEmptyList() {
        ImageComparison imageComparison = new ImageComparison();
        assertEquals(Collections.emptyList(), imageComparison.returnEmptyList());
    }
    
    @Test
    public void testReturnEmptyListWithItems() {
        ImageComparison imageComparison = new ImageComparison();
        List<Object> expected = new ArrayList<>();
        expected.add("item1");
        expected.add("item2");

        assertEquals(expected, imageComparison.returnEmptyList());
    }

    @Test
    public void testReturnEmptyListWithNull() {
        ImageComparison imageComparison = new ImageComparison();
        assertNull(imageComparison.returnEmptyList());
    }
}
