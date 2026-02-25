package com.hisen.bean.entity;

import org.junit.jupiter.api.Before;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class addCriterionTest {
    private UserInfoExample userInfoExample;

    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }

    @Test
    public void testAddCriterionNotThrowException() {
        assertDoesNotThrow(() -> userInfoExample.addCriterion("condition", "value1", "value2", "property"));
    }

    @Test
    public void testAddCriterionThrowExceptionWhenValue1IsNull() {
        RuntimeException exception = assertThrows(RuntimeException.class, () ->
                userInfoExample.addCriterion("condition", null, "value2", "property"));
        assertEquals("Between values for property cannot be null", exception.getMessage());
    }

    @Test
    public void testAddCriterionThrowExceptionWhenValue2IsNull() {
        RuntimeException exception = assertThrows(RuntimeException.class, () ->
                userInfoExample.addCriterion("condition", "value1", null, "property"));
        assertEquals("Between values for property cannot be null", exception.getMessage());
    }
}
