package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class createRectangleTest {

    @Test
    public void testCreateRectangle_withMatrixAsNull() {
        ImageComparison imageComparison = new ImageComparison();
        Rectangle result = imageComparison.createRectangle();
        assertNull(result);
    }

    @Test
    public void testCreateRectangle_withMatrixAsEmpty() {
        ImageComparison imageComparison = new ImageComparison();
        imageComparison.matrix = new int[0][0];
        Rectangle result = imageComparison.createRectangle();
        assertNull(result);
    }

    @Test
    public void testCreateRectangle_withMatrixContainingCounter() {
        ImageComparison imageComparison = new ImageComparison();
        int[][] matrix = {
            { 1, 2, 3 },
            { 4, 5, 6 },
            { 7, 8, 9 }
        };
        imageComparison.matrix = matrix;
        Rectangle result = imageComparison.createRectangle();
        assertNotNull(result);
        // Add assertions for the expected values of the rectangle coordinates
    }

    @Test
    public void testCreateRectangle_withMatrixContainingNoCounter() {
        ImageComparison imageComparison = new ImageComparison();
        int[][] matrix = {
            { 1, 2, 3 },
            { 4, 5, 6 },
            { 7, 8, 9 }
        };
        imageComparison.matrix = matrix;
        Rectangle result = imageComparison.createRectangle();
        assertNull(result);
    }

    @Test
    public void testCreateRectangle_withMatrixContainingSingleCounter() {
        ImageComparison imageComparison = new ImageComparison();
        int[][] matrix = {
            { 0, 0, 0 },
            { 0, 1, 0 },
            { 0, 0, 0 }
        };
        imageComparison.matrix = matrix;
        Rectangle result = imageComparison.createRectangle();
        assertNotNull(result);
        // Add assertions for the expected values of the rectangle coordinates
    }
}
