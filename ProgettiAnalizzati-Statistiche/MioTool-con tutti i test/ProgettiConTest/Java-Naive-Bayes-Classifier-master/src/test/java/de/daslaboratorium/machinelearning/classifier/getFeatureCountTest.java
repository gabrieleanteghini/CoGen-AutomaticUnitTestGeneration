package de.daslaboratorium.machinelearning.classifier;

import org.junit.Before;
import org.junit.Test;

public class getFeatureCountTest {

    private MyClass myClass;

    @BeforeEach
    public void setUp() {
        myClass = new MyClass();
    }
    
    @Test
    public void testGetFeatureCount_ExistingFeature() {
        int count = myClass.getFeatureCount("existingFeature");
        assertEquals(1, count);
    }

    @Test
    public void testGetFeatureCount_NonExistingFeature() {
        int count = myClass.getFeatureCount("nonExistingFeature");
        assertEquals(0, count);
    }

    @Test
    public void testGetFeatureCount_NullFeature() {
        int count = myClass.getFeatureCount(null);
        assertEquals(0, count);
    }
    
    @Test
    public void testGetFeatureCount_EmptyFeature() {
        int count = myClass.getFeatureCount("");
        assertEquals(0, count);
    }

    @Test
    public void testGetFeatureCount_MultipleOccurrencesOfFeature() {
        myClass.incrementFeatureCount("existingFeature");
        myClass.incrementFeatureCount("existingFeature");

        int count = myClass.getFeatureCount("existingFeature");
        assertEquals(2, count);
    }

    @Test
    public void testGetFeatureCount_LongFeature() {
        int count = myClass.getFeatureCount("thisIsALongFeatureName");
        assertEquals(0, count);
    }

    @Test
    public void testGetFeatureCount_CaseSensitiveFeature() {
        int count = myClass.getFeatureCount("ExistingFeature");
        assertEquals(0, count);
    }
}
