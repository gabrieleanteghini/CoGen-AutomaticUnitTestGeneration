package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserTypeLessThanTest {
    private UserInfoExample example;
    private UserInfoExample.Criteria criteria;
    
    @Before
    public void setUp() {
        example = new UserInfoExample();
        criteria = example.new Criteria();
    }
    
    @Test
    public void testAndUserTypeLessThan() {
        Integer value = 10;
        UserInfoExample.Criteria result = criteria.andUserTypeLessThan(value);
        
        assertNotNull(result);
        assertSame(criteria, result);
        assertEquals("user_type <", criteria.getCriterion().getCondition());
        assertEquals(value, criteria.getCriterion().getValue());
        assertEquals("userType", criteria.getCriterion().getProperty());
    }
}
