package de.daslaboratorium.machinelearning.classifier;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

public class getProbabilityTest {

    @Test
    public void testGetProbability() {
        // Test case 1: probability is 0.0f
        Classification<String, Integer> classification1 = new Classification<>(null, null, 0.0f);
        assertEquals(0.0f, classification1.getProbability(), 0.0001f);

        // Test case 2: probability is 1.0f
        Classification<String, Integer> classification2 = new Classification<>(null, null, 1.0f);
        assertEquals(1.0f, classification2.getProbability(), 0.0001f);

        // Test case 3: probability is 0.5f
        Classification<String, Integer> classification3 = new Classification<>(null, null, 0.5f);
        assertEquals(0.5f, classification3.getProbability(), 0.0001f);
    }

}
