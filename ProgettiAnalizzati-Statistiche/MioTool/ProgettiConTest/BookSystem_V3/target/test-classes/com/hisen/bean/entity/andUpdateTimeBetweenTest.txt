package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.Date;

public class andUpdateTimeBetweenTest {

    @Test
    public void testAndUpdateTimeBetween() {
        UserInfoExample example = new UserInfoExample();
        Date value1 = new Date(); // Specify the appropriate values for value1 and value2
        Date value2 = new Date();
        
        Criteria result = example.andUpdateTimeBetween(value1, value2);
        
        assertNotNull(result);
        // Add additional assertions as needed
    }
    
    @Test
    public void testAndUpdateTimeBetween_WithNullValues() {
        UserInfoExample example = new UserInfoExample();
        
        Criteria result = example.andUpdateTimeBetween(null, null);
        
        assertNotNull(result);
    }

    @Test
    public void testAndUpdateTimeBetween_WithSameValues() {
        UserInfoExample example = new UserInfoExample();
        Date value = new Date();
        
        Criteria result = example.andUpdateTimeBetween(value, value);
        
        assertNotNull(result);
    }

    @Test
    public void testAndUpdateTimeBetween_WithValidValues() {
        UserInfoExample example = new UserInfoExample();
        Date value1 = new Date(2022, 1, 1);
        Date value2 = new Date(2022, 1, 10);
        
        Criteria result = example.andUpdateTimeBetween(value1, value2);
        
        assertNotNull(result);
        // Add additional assertions as needed
    }
    
    // Add more test methods for other scenarios if required
    
}
