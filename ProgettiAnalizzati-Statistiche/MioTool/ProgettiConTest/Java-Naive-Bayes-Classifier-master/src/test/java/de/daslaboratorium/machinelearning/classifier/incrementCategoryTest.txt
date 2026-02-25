package de.daslaboratorium.machinelearning.classifier;

import org.junit.Before;
import org.junit.Test;

public class incrementCategoryTest {

    private YourClassName yourClass;

    @BeforeEach
    public void setUp() {
        yourClass = new YourClassName();
    }

    @Test
    public void testIncrementCategory() {
        // Test with a new category
        yourClass.incrementCategory("category1");
        assertEquals(1, yourClass.totalCategoryCount.get("category1"));

        // Test with an existing category
        yourClass.incrementCategory("category2");
        yourClass.incrementCategory("category2");
        assertEquals(2, yourClass.totalCategoryCount.get("category2"));

        // Test with null category
        assertThrows(NullPointerException.class, () -> yourClass.incrementCategory(null));
    }

}
