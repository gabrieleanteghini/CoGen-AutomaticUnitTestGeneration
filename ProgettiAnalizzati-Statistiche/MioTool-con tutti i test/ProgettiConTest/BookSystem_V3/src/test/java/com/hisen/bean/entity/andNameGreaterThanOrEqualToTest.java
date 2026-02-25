package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class andNameGreaterThanOrEqualToTest {
    
    @Test
    public void testAndNameGreaterThanOrEqualTo() {
        // Create an instance of UserInfoExample
        UserInfoExample example = new UserInfoExample();
        
        // Call the method being tested
        Criteria result = example.andNameGreaterThanOrEqualTo("John");
        
        // Assertions
        assertNotNull(result);
        // Add more assertions here if needed
    }
}
