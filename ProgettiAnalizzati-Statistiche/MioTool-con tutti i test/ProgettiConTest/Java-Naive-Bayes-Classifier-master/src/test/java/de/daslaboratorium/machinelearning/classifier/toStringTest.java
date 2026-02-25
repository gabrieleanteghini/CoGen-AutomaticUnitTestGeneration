package de.daslaboratorium.machinelearning.classifier;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

public class toStringTest {

    @Test
    public void testToString() {
        // Create a Classification object
        Classification<String, Integer> classification = new Classification<>(null, null, 0.5f);

        // Define the expected result
        String expected = "Classification [category=null, probability=0.5, featureset=null]";

        // Get the actual result
        String actual = classification.toString();

        // Assert that the actual result matches the expected result
        assertEquals(expected, actual);
    }

}
