package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andCreateTimeNotEqualToTest {

    @Test
    public void testAndCreateTimeNotEqualTo() {
        // Prepare test data
        Date value = new Date();

        // Create instance of UserInfoExample
        UserInfoExample example = new UserInfoExample();

        // Perform the method call
        Criteria result = example.andCreateTimeNotEqualTo(value);

        // Assert the result
        assertNotNull(result);
    }

    @Test
    public void testAndCreateTimeNotEqualTo_NullValue() {
        // Create instance of UserInfoExample
        UserInfoExample example = new UserInfoExample();

        // Perform the method call
        Criteria result = example.andCreateTimeNotEqualTo(null);

        // Assert the result
        assertNotNull(result);
        assertNotNull(result.getCriteriaList());
        assertFalse(result.isValid());
        assertEquals(1, result.getCriteriaList().size());
        Criteria.CriteriaEntry criteriaEntry = result.getCriteriaList().get(0);
        assertNotNull(criteriaEntry);
        assertEquals("create_time <>", criteriaEntry.getCondition());
        assertNull(criteriaEntry.getValue());
        assertNull(criteriaEntry.getKey());
        assertNull(criteriaEntry.getDateValue());
        assertNull(criteriaEntry.getStringValue());
    }

    @Test
    public void testAndCreateTimeNotEqualTo_CustomObjectValue() {
        // Prepare test data
        CustomObject value = new CustomObject();

        // Create instance of UserInfoExample
        UserInfoExample example = new UserInfoExample();

        // Perform the method call
        Criteria result = example.andCreateTimeNotEqualTo(value);

        // Assert the result
        assertNotNull(result);
        assertNotNull(result.getCriteriaList());
        assertTrue(result.isValid());
        assertEquals(1, result.getCriteriaList().size());
        Criteria.CriteriaEntry criteriaEntry = result.getCriteriaList().get(0);
        assertNotNull(criteriaEntry);
        assertEquals("create_time <>", criteriaEntry.getCondition());
        assertNull(criteriaEntry.getValue());
        assertNull(criteriaEntry.getKey());
        assertNull(criteriaEntry.getDateValue());
        assertNull(criteriaEntry.getStringValue());
    }
}
