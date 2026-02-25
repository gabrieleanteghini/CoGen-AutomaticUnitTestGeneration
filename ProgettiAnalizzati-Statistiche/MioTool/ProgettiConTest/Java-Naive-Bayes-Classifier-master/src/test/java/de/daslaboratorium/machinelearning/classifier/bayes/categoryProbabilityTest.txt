package de.daslaboratorium.machinelearning.classifier.bayes;

import org.junit.Before;
import org.junit.Test;
import java.util.Arrays;
import java.util.Collection;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import java.util.ArrayList;

public class categoryProbabilityTest {

    private BayesClassifier<String, String> classifier;

    @Before
    public void setup() {
        classifier = new BayesClassifier<>();
    }

    @Test
    public void testCategoryProbability() {
        Collection<String> features = Arrays.asList("feature1", "feature2", "feature3");
        String category = "category1";
        float probability = classifier.categoryProbability(features, category);
        assertEquals(0.0f, probability);

        features = Arrays.asList("feature1", "feature2");
        category = "category1";
        probability = classifier.categoryProbability(features, category);
        assertEquals(0.0f, probability);

        features = Arrays.asList("feature1", "feature2", "feature3");
        category = "category2";
        probability = classifier.categoryProbability(features, category);
        assertEquals(0.0f, probability);

        features = Arrays.asList("feature1", "feature3");
        category = "category2";
        probability = classifier.categoryProbability(features, category);
        assertEquals(0.0f, probability);

        // New tests
        features = Arrays.asList("feature1", "feature2", "feature3");
        category = "category1";
        probability = classifier.categoryProbability(features, category);
        assertNotEquals(0.0f, probability);

        features = Arrays.asList("feature4", "feature5");
        category = "category1";
        probability = classifier.categoryProbability(features, category);
        assertEquals(0.0f, probability);

        features = new ArrayList<>();
        category = "category1";
        probability = classifier.categoryProbability(features, category);
        assertEquals(0.0f, probability);

        features = Arrays.asList("feature1", "feature2", "feature3");
        category = "category3";
        probability = classifier.categoryProbability(features, category);
        assertEquals(0.0f, probability);
    }
}
