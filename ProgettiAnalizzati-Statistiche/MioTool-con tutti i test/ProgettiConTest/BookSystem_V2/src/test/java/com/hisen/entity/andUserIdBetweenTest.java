package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class andUserIdBetweenTest {

    @Test
    public void testAndUserIdBetween() {
        UserExample example = new UserExample();
        UserExample.Criteria criteria = example.andUserIdBetween(1, 10);
        
        assertNotNull(criteria);
        
        // Add your assertions here
        // For example:
        // assertEquals("user_id between", criteria.getCriterion());
        // assertEquals(1, criteria.getValue1());
        // assertEquals(10, criteria.getValue2());
        // assertEquals("userId", criteria.getField());
    }
}
