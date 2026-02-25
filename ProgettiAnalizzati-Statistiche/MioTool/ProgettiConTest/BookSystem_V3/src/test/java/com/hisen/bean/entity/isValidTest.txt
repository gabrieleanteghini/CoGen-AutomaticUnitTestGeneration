package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class isValidTest {

    UserInfoExample userInfoExample;

    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }

    @Test
    public void testIsValid_whenCriteriaIsEmpty_returnFalse() {
        boolean result = userInfoExample.isValid();
        assertFalse(result);
    }

    @Test
    public void testIsValid_whenCriteriaIsNotEmpty_returnTrue() {
        // Set up criteria
        userInfoExample.criteria.add("some criteria");

        boolean result = userInfoExample.isValid();
        assertTrue(result);
    }

    @Test
    public void testIsValid_whenCriteriaIsNull_returnFalse() {
        userInfoExample.criteria = null;
        
        boolean result = userInfoExample.isValid();
        assertFalse(result);
    }

    @Test
    public void testIsValid_whenCriteriaContainsNullElements_returnTrue() {
        userInfoExample.criteria.add(null);

        boolean result = userInfoExample.isValid();
        assertTrue(result);
    }
}
