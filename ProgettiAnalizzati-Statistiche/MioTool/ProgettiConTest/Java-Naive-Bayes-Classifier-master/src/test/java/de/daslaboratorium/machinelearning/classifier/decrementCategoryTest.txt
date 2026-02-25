package de.daslaboratorium.machinelearning.classifier;

import org.junit.Before;
import org.junit.Test;

public class decrementCategoryTest {
    private YourClassName yourObject;

    @Before
    public void setUp() {
        yourObject = new YourClassName();
    }

    @Test
    public void testDecrementCategoryExistingCount() {
        K category = // Provide a valid category value
        yourObject.totalCategoryCount.put(category, 2);
        yourObject.decrementCategory(category);
        assertEquals(1, yourObject.totalCategoryCount.get(category));
    }

    @Test
    public void testDecrementCategoryNonExistingCount() {
        K category = // Provide a valid category value
        yourObject.decrementCategory(category);
        assertNull(yourObject.totalCategoryCount.get(category));
    }

    @Test
    public void testDecrementCategoryZeroCount() {
        K category = // Provide a valid category value
        yourObject.totalCategoryCount.put(category, 0);
        yourObject.decrementCategory(category);
        assertNull(yourObject.totalCategoryCount.get(category));
    }

    @Test
    public void testDecrementCategoryNegativeCount() {
        K category = // Provide a valid category value
        yourObject.totalCategoryCount.put(category, -1);
        yourObject.decrementCategory(category);
        assertNull(yourObject.totalCategoryCount.get(category));
    }

    @Test
    public void testDecrementCategoryExistingCountMultipleTimes() {
        K category = // Provide a valid category value
        yourObject.totalCategoryCount.put(category, 3);
        yourObject.decrementCategory(category);
        yourObject.decrementCategory(category);
        assertEquals(1, yourObject.totalCategoryCount.get(category));
    }
}
