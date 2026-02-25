package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Before;
import org.junit.jupiter.api.Test;

public class andIdBetweenTest {
    
    private UserInfoExample userInfoExample;
    
    @Before
    public void setup() {
        userInfoExample = new UserInfoExample();
    }
    
    @Test
    public void testAndIdBetween() {
        Integer value1 = 10;
        Integer value2 = 20;
        
        UserInfoExample.Criteria result = userInfoExample.andIdBetween(value1, value2);
        
        // Assertions
        assertNotNull(result);
        // Add more assertions if necessary
    }
}
