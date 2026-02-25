package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUpdateTimeNotBetweenTest {

    @Test
    public void testAndUpdateTimeNotBetween() {
        UserInfoExample example = new UserInfoExample();
        Date value1 = new Date();
        Date value2 = new Date();
        Criteria result = example.andUpdateTimeNotBetween(value1, value2);
        
        assertNotNull(result);
        // Add more assertions if needed
    }
    
    @Test
    public void testAndUpdateTimeNotBetween_NullValue1() {
        UserInfoExample example = new UserInfoExample();
        Date value1 = null;
        Date value2 = new Date();
        Criteria result = example.andUpdateTimeNotBetween(value1, value2);
        
        assertNotNull(result);
        // Add more assertions if needed
    }
    
    @Test
    public void testAndUpdateTimeNotBetween_NullValue2() {
        UserInfoExample example = new UserInfoExample();
        Date value1 = new Date();
        Date value2 = null;
        Criteria result = example.andUpdateTimeNotBetween(value1, value2);
        
        assertNotNull(result);
        // Add more assertions if needed
    }
    
    @Test
    public void testAndUpdateTimeNotBetween_NullValues() {
        UserInfoExample example = new UserInfoExample();
        Date value1 = null;
        Date value2 = null;
        Criteria result = example.andUpdateTimeNotBetween(value1, value2);
        
        assertNotNull(result);
        // Add more assertions if needed
    }
}
