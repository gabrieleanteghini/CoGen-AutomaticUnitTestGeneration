package de.daslaboratorium.machinelearning.classifier;

import org.evosuite.shaded.javassist.tools.reflect.Sample;
import org.junit.Before;
import org.junit.Test;

import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

public class getCategoriesTotalTest {
    private SampleClass sampleClass;
    
    @Before
    public void setUp() {
        Sample = new SampleClass();
    }
    
    @Test
    public void testGetCategoriesTotal_withEmptyTotalCategoryCount_shouldReturnZero() {
        assertEquals(0, sampleClass.getCategoriesTotal());
    }
    
    @Test
    public void testGetCategoriesTotal_withTotalCategoryCountHavingSingleValue_shouldReturnTheValue() {
        Map<Integer, Integer> totalCategoryCount = new HashMap<>();
        totalCategoryCount.put(1, 10);
        sampleClass.totalCategoryCount = totalCategoryCount;
        
        assertEquals(10, sampleClass.getCategoriesTotal());
    }
    
    @Test
    public void testGetCategoriesTotal_withTotalCategoryCountHavingMultipleValues_shouldReturnSumOfValues() {
        Map<Integer, Integer> totalCategoryCount = new HashMap<>();
        totalCategoryCount.put(1, 10);
        totalCategoryCount.put(2, 20);
        totalCategoryCount.put(3, 30);
        sampleClass.totalCategoryCount = totalCategoryCount;
        
        assertEquals(60, sampleClass.getCategoriesTotal());
    }
    
    @Test
    public void testGetCategoriesTotal_withNoTotalCategoryCount_shouldReturnZero() {
        assertEquals(0, sampleClass.getCategoriesTotal());
    }
    
    @Test
    public void testGetCategoriesTotal_withTotalCategoryCountHavingNegativeValues_shouldReturnSumOfAbsoluteValues() {
        Map<Integer, Integer> totalCategoryCount = new HashMap<>();
        totalCategoryCount.put(1, 10);
        totalCategoryCount.put(2, -5);
        totalCategoryCount.put(3, -7);
        sampleClass.totalCategoryCount = totalCategoryCount;
        
        assertEquals(22, sampleClass.getCategoriesTotal());
    }
    
    @Test
    public void testGetCategoriesTotal_withTotalCategoryCountHavingZeroValues_shouldReturnZero() {
        Map<Integer, Integer> totalCategoryCount = new HashMap<>();
        totalCategoryCount.put(1, 0);
        totalCategoryCount.put(2, 0);
        totalCategoryCount.put(3, 0);
        sampleClass.totalCategoryCount = totalCategoryCount;
        
        assertEquals(0, sampleClass.getCategoriesTotal());
    }
    
    @Test
    public void testGetCategoriesTotal_withTotalCategoryCountHavingNullValues_shouldReturnZero() {
        Map<Integer, Integer> totalCategoryCount = new HashMap<>();
        totalCategoryCount.put(1, null);
        totalCategoryCount.put(2, null);
        totalCategoryCount.put(3, null);
        sampleClass.totalCategoryCount = totalCategoryCount;
        
        assertEquals(0, sampleClass.getCategoriesTotal());
    }
}
