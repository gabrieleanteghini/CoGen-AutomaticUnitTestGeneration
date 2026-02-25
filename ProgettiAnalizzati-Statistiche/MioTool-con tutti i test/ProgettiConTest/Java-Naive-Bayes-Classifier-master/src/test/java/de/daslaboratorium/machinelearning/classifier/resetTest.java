package de.daslaboratorium.machinelearning.classifier;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import java.util.Hashtable;
import java.util.LinkedList;

public class resetTest {

    private YourClassName testObject;

    @BeforeEach
    public void setUp() {
        testObject = new YourClassName();
    }

    @Test
    public void testReset() {
        assertNotNull(testObject.featureCountPerCategory);
        assertNotNull(testObject.totalFeatureCount);
        assertNotNull(testObject.totalCategoryCount);
        assertNotNull(testObject.memoryQueue);

        testObject.reset();

        assertNotNull(testObject.featureCountPerCategory);
        assertNotSame(testObject.featureCountPerCategory, testObject.featureCountPerCategory);
        assertNotNull(testObject.totalFeatureCount);
        assertNotSame(testObject.totalFeatureCount, testObject.totalFeatureCount);
        assertNotNull(testObject.totalCategoryCount);
        assertNotSame(testObject.totalCategoryCount, testObject.totalCategoryCount);
        assertNotNull(testObject.memoryQueue);
        assertNotSame(testObject.memoryQueue, testObject.memoryQueue);
    }

    @Test
    public void testResetWithEmptyData() {
        testObject.featureCountPerCategory = new Hashtable<>();
        testObject.totalFeatureCount = new Hashtable<>();
        testObject.totalCategoryCount = new Hashtable<>();
        testObject.memoryQueue = new LinkedList<>();

        testObject.reset();

        assertNotNull(testObject.featureCountPerCategory);
        assertNotSame(testObject.featureCountPerCategory, testObject.featureCountPerCategory);
        assertNotNull(testObject.totalFeatureCount);
        assertNotSame(testObject.totalFeatureCount, testObject.totalFeatureCount);
        assertNotNull(testObject.totalCategoryCount);
        assertNotSame(testObject.totalCategoryCount, testObject.totalCategoryCount);
        assertNotNull(testObject.memoryQueue);
        assertNotSame(testObject.memoryQueue, testObject.memoryQueue);
    }

    @Test
    public void testResetWithExistingData() {
        testObject.featureCountPerCategory = new Hashtable<>();
        testObject.featureCountPerCategory.put("Category1", new Hashtable<>());
        testObject.featureCountPerCategory.get("Category1").put("Feature1", 5);
        testObject.totalFeatureCount = new Hashtable<>();
        testObject.totalFeatureCount.put("Feature1", 10);
        testObject.totalCategoryCount = new Hashtable<>();
        testObject.totalCategoryCount.put("Category1", 100);
        testObject.memoryQueue = new LinkedList<>();

        testObject.reset();

        assertNotNull(testObject.featureCountPerCategory);
        assertNotSame(testObject.featureCountPerCategory, testObject.featureCountPerCategory);
        assertNotNull(testObject.totalFeatureCount);
        assertNotSame(testObject.totalFeatureCount, testObject.totalFeatureCount);
        assertNotNull(testObject.totalCategoryCount);
        assertNotSame(testObject.totalCategoryCount, testObject.totalCategoryCount);
        assertNotNull(testObject.memoryQueue);
        assertNotSame(testObject.memoryQueue, testObject.memoryQueue);
        assertTrue(testObject.featureCountPerCategory.isEmpty());
        assertTrue(testObject.totalFeatureCount.isEmpty());
        assertTrue(testObject.totalCategoryCount.isEmpty());
    }

    @Test
    public void testResetWithNullData() {
        testObject.featureCountPerCategory = null;
        testObject.totalFeatureCount = null;
        testObject.totalCategoryCount = null;
        testObject.memoryQueue = null;

        testObject.reset();

        assertNotNull(testObject.featureCountPerCategory);
        assertNotSame(testObject.featureCountPerCategory, testObject.featureCountPerCategory);
        assertNotNull(testObject.totalFeatureCount);
        assertNotSame(testObject.totalFeatureCount, testObject.totalFeatureCount);
        assertNotNull(testObject.totalCategoryCount);
        assertNotSame(testObject.totalCategoryCount, testObject.totalCategoryCount);
        assertNotNull(testObject.memoryQueue);
        assertNotSame(testObject.memoryQueue, testObject.memoryQueue);
    }
}
