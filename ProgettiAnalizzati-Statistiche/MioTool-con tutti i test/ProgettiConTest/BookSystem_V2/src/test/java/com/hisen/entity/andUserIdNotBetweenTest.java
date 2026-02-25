package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserIdNotBetweenTest {
    
    @Test
    public void testAndUserIdNotBetween() {
        UserExample.Criteria criteria = new UserExample.Criteria();
        UserExample.Criteria updatedCriteria = criteria.andUserIdNotBetween(5, 10);

        // Add your assertions here
        // For example:
        assertEquals(5, updatedCriteria.getValue1());
        assertEquals(10, updatedCriteria.getValue2());
        assertEquals("user_id not between", updatedCriteria.getCriterion());
        assertEquals("userId", updatedCriteria.getField());
    }

}
