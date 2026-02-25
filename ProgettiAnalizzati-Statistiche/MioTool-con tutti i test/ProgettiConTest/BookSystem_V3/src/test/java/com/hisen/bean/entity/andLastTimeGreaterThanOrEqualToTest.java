package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andLastTimeGreaterThanOrEqualToTest {

    @Test
    public void testAndLastTimeGreaterThanOrEqualTo() {
        UserInfoExample example = new UserInfoExample();
        Date value = // Set the value of Date here
        
        Criteria result = example.andLastTimeGreaterThanOrEqualTo(value);
        
        assertNotNull(result);
        // More assertions...
    }
    
    @Test
    public void testAndLastTimeGreaterThanOrEqualTo_withNullValue() {
        UserInfoExample example = new UserInfoExample();
        Date value = null;
        
        Criteria result = example.andLastTimeGreaterThanOrEqualTo(value);
        
        assertNotNull(result);
        // More assertions...
    }
    
    @Test
    public void testAndLastTimeGreaterThanOrEqualTo_withExistingValue() {
        UserInfoExample example = new UserInfoExample();
        Date value = // Set an existing Date value here
        
        Criteria result = example.andLastTimeGreaterThanOrEqualTo(value);
        
        assertNotNull(result);
        // More assertions...
    }
}
