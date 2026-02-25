package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUpdateTimeIsNullTest {
    
    private UserInfoExample example;
    
    @Before
    public void setUp() {
        example = new UserInfoExample();
    }
    
    @Test
    public void testAndUpdateTimeIsNull() {
        Criteria criteria = example.andUpdateTimeIsNull();
        assertNotNull(criteria);
        
        // Add your assertions here
        
        // Example assertion
        // assertEquals("update_time is null", criteria.getCriterion());
    }
    
}
