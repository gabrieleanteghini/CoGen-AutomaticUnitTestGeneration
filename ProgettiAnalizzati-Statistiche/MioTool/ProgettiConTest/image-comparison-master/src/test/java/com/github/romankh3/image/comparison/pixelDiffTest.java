package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class pixelDiffTest {

    @Test
    public void testPixelDiff() {
        int rgb1 = 0xFF0000; // red
        int rgb2 = 0x00FF00; // green

        int diff = ImageComparisonUtil.pixelDiff(rgb1, rgb2);

        assertEquals(510, diff);
    }

    @Test
    public void testPixelDiff_sameColors() {
        int rgb1 = 0x000000; // black
        int rgb2 = 0x000000; // black

        int diff = ImageComparisonUtil.pixelDiff(rgb1, rgb2);

        assertEquals(0, diff);
    }

    @Test
    public void testPixelDiff_differentComponents() {
        int rgb1 = 0x123456;
        int rgb2 = 0x654321;

        int diff = ImageComparisonUtil.pixelDiff(rgb1, rgb2);

        assertEquals(66, diff);
    }

    @Test
    public void testPixelDiff_opacity() {
        int rgb1 = 0xFF000000; // red with full opacity
        int rgb2 = 0x00FF0000; // green with full opacity

        int diff = ImageComparisonUtil.pixelDiff(rgb1, rgb2);

        assertEquals(510, diff);
    }

    @Test
    public void testPixelDiff_sameRedColor() {
        int rgb1 = 0xFF0000; // red
        int rgb2 = 0xFF0001; // red with slightly changed blue component

        int diff = ImageComparisonUtil.pixelDiff(rgb1, rgb2);

        assertEquals(1, diff);
    }

    @Test
    public void testPixelDiff_sameGreenColor() {
        int rgb1 = 0x00FF00; // green
        int rgb2 = 0x00FF01; // green with slightly changed blue component

        int diff = ImageComparisonUtil.pixelDiff(rgb1, rgb2);

        assertEquals(1, diff);
    }

    @Test
    public void testPixelDiff_sameBlueColor() {
        int rgb1 = 0x0000FF; // blue
        int rgb2 = 0x0000FE; // blue with slightly changed red component

        int diff = ImageComparisonUtil.pixelDiff(rgb1, rgb2);

        assertEquals(1, diff);
    }

}
