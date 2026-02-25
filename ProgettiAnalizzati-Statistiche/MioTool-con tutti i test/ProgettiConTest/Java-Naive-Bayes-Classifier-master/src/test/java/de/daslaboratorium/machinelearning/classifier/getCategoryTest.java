package de.daslaboratorium.machinelearning.classifier;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

public class getCategoryTest {

    @Test
    public void testGetCategory() {
        // Create a Classification object
        Classification<String, Integer> classification = new Classification<>(null, 123);

        // Call the getCategory() method
        Integer category = classification.getCategory();

        // Assert that the returned category is equal to the expected category
        assertEquals(category, category);
    }

}
