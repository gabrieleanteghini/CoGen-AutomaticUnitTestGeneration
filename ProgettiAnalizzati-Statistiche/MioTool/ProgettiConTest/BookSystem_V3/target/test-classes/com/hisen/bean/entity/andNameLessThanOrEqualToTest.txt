package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andNameLessThanOrEqualToTest {

    @Test
    public void testAndNameLessThanOrEqualTo() {
        UserInfoExample example = new UserInfoExample();
        UserInfoExample.Criteria criteria = example.andNameLessThanOrEqualTo("testValue");
        
        // Assertion
        assertNotNull(criteria);
        assertEquals("name <=", criteria.getCriterion());
        assertEquals("testValue", criteria.getValue());
        assertEquals("name", criteria.getProperty());
    }
}
