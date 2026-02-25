package de.daslaboratorium.machinelearning.classifier;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

import java.util.Dictionary;
import java.util.Hashtable;

public class incrementFeatureTest {

    private Classifier classifier;

    @SuppressWarnings("rawtypes")
    @Before
    public void setup() {
        classifier = new Classifier();
    }

    @Test
    public void testIncrementFeature_whenFeatureAndCategoryNotPresent_shouldAddFeatureAndCategory() {
        String feature = "feature1";
        String category = "category1";

        classifier.incrementFeature(feature, category);

        Dictionary<String, Integer> featureCountPerCategory = classifier.featureCountPerCategory;
        assertEquals(1, featureCountPerCategory.size());
        assertTrue(featureCountPerCategory.containsKey(category));

        Dictionary<String, Integer> featuresForCategory = featureCountPerCategory.get(category);
        assertEquals(1, featuresForCategory.size());
        assertTrue(featuresForCategory.containsKey(feature));
        assertEquals(1, featuresForCategory.get(feature));

        Dictionary<String, Integer> totalFeatureCount = classifier.totalFeatureCount;
        assertEquals(1, totalFeatureCount.size());
        assertTrue(totalFeatureCount.containsKey(feature));
        assertEquals(1, totalFeatureCount.get(feature));
    }

    @Test
    public void testIncrementFeature_whenFeatureAndCategoryPresent_shouldIncrementFeatureCount() {
        String feature = "feature1";
        String category = "category1";
        classifier.incrementFeature(feature, category);

        classifier.incrementFeature(feature, category);

        Dictionary<String, Integer> featureCountPerCategory = classifier.featureCountPerCategory;
        assertEquals(1, featureCountPerCategory.size());
        assertTrue(featureCountPerCategory.containsKey(category));

        Dictionary<String, Integer> featuresForCategory = featureCountPerCategory.get(category);
        assertEquals(1, featuresForCategory.size());
        assertTrue(featuresForCategory.containsKey(feature));
        assertEquals(2, featuresForCategory.get(feature));

        Dictionary<String, Integer> totalFeatureCount = classifier.totalFeatureCount;
        assertEquals(1, totalFeatureCount.size());
        assertTrue(totalFeatureCount.containsKey(feature));
        assertEquals(2, totalFeatureCount.get(feature));
    }

    @Test
    public void testIncrementFeature_whenExistingFeatureAndDifferentCategory_shouldIncrementFeatureCountAndAddCategory() {
        String feature = "feature1";
        String category1 = "category1";
        String category2 = "category2";
        classifier.incrementFeature(feature, category1);

        classifier.incrementFeature(feature, category2);

        Dictionary<String, Integer> featureCountPerCategory = classifier.featureCountPerCategory;
        assertEquals(2, featureCountPerCategory.size());
        assertTrue(featureCountPerCategory.containsKey(category1));
        assertTrue(featureCountPerCategory.containsKey(category2));

        Dictionary<String, Integer> featuresForCategory1 = featureCountPerCategory.get(category1);
        assertEquals(1, featuresForCategory1.size());
        assertTrue(featuresForCategory1.containsKey(feature));
        assertEquals(1, featuresForCategory1.get(feature));

        Dictionary<String, Integer> featuresForCategory2 = featureCountPerCategory.get(category2);
        assertEquals(1, featuresForCategory2.size());
        assertTrue(featuresForCategory2.containsKey(feature));
        assertEquals(1, featuresForCategory2.get(feature));

        Dictionary<String, Integer> totalFeatureCount = classifier.totalFeatureCount;
        assertEquals(1, totalFeatureCount.size());
        assertTrue(totalFeatureCount.containsKey(feature));
        assertEquals(2, totalFeatureCount.get(feature));
    }

    @Test
    public void testIncrementFeature_whenNewFeatureAndExistingCategory_shouldAddFeatureAndIncrementCategoryCount() {
        String feature1 = "feature1";
        String feature2 = "feature2";
        String category = "category1";
        classifier.incrementFeature(feature1, category);

        classifier.incrementFeature(feature2, category);

        Dictionary<String, Integer> featureCountPerCategory = classifier.featureCountPerCategory;
        assertEquals(1, featureCountPerCategory.size());
        assertTrue(featureCountPerCategory.containsKey(category));

        Dictionary<String, Integer> featuresForCategory = featureCountPerCategory.get(category);
        assertEquals(2, featuresForCategory.size());
        assertTrue(featuresForCategory.containsKey(feature1));
        assertEquals(1, featuresForCategory.get(feature1));
        assertTrue(featuresForCategory.containsKey(feature2));
        assertEquals(1, featuresForCategory.get(feature2));

        Dictionary<String, Integer> totalFeatureCount = classifier.totalFeatureCount;
        assertEquals(2, totalFeatureCount.size());
        assertTrue(totalFeatureCount.containsKey(feature1));
        assertEquals(1, totalFeatureCount.get(feature1));
        assertTrue(totalFeatureCount.containsKey(feature2));
        assertEquals(1, totalFeatureCount.get(feature2));
    }
}
