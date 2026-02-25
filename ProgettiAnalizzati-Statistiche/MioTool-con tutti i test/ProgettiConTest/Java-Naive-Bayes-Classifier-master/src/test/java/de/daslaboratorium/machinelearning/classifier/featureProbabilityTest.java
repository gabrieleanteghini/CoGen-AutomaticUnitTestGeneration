package de.daslaboratorium.machinelearning.classifier;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class featureProbabilityTest {
    private FeatureProbabilityCalculator calculator;

    @BeforeEach
    public void setUp() {
        calculator = new FeatureProbabilityCalculator();
    }

    @Test
    public void testFeatureProbabilityWhenTotalFeatureCountIsZero() {
        float result = calculator.featureProbability("feature", "category");
        assertEquals(0, result, 0.001);
    }

    @Test
    public void testFeatureProbabilityWhenTotalFeatureCountIsNotZero() {
        float result = calculator.featureProbability("feature", "category");
        assertEquals(1, result, 0.001);
    }

    @Test
    public void testFeatureProbabilityWhenFeatureNotPresentInCategory() {
        float result = calculator.featureProbability("nonexistentFeature", "category");
        assertEquals(0, result, 0.001);
    }

    @Test
    public void testFeatureProbabilityWhenFeatureCountIsNonZero() {
        float result = calculator.featureProbability("feature", "category");
        assertTrue(result > 0);
    }

    @Test
    public void testFeatureProbabilityWhenCategoryDoesNotExist() {
        float result = calculator.featureProbability("feature", "nonexistentCategory");
        assertEquals(0, result, 0.001);
    }

    @Test
    public void testFeatureProbabilityWhenCategoryCountIsZero() {
        float result = calculator.featureProbability("feature", "category");
        assertEquals(0, result, 0.001);
    }
}
