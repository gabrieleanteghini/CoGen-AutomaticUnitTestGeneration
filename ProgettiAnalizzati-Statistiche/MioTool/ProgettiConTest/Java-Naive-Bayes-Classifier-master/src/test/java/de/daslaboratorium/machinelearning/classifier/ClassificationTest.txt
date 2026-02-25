package de.daslaboratorium.machinelearning.classifier;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

import java.util.Arrays;
import java.util.Collection;

public class ClassificationTest {

    @Test
    public void testConstructorWithProbability() {
        // Set up
        Collection<String> featureset = new ArrayList<>();
        String category = "Category";
        float probability = 0.8f;

        // Execute
        Classification<String, String> classification = new Classification<>(featureset, category, probability);

        // Assert
        assertEquals(featureset, classification.getFeatureset());
        assertEquals(category, classification.getCategory());
        assertEquals(probability, classification.getProbability(), 0.001);
    }

    @Test
    public void testConstructorWithDefaultProbability() {
        // Set up
        Collection<String> featureset = new ArrayList<>();
        String category = "Category";

        // Execute
        Classification<String, String> classification = new Classification<>(featureset, category);

        // Assert
        assertEquals(featureset, classification.getFeatureset());
        assertEquals(category, classification.getCategory());
        assertEquals(1.0f, classification.getProbability(), 0.001);
    }
}
