package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserIdInTest {

    @Test
    public void testAndUserIdIn() {
        // Test data
        UserExample userExample = new UserExample();
        List<Integer> values = Arrays.asList(1, 2, 3);
        
        // Execute the method
        Criteria result = userExample.andUserIdIn(values);
        
        // Assertions
        assertNotNull(result);
        // Add more assertions as needed
        
        // Additional assertions for specific scenarios
        // For example, if the method modifies the instance state, you might check that here
    }
}
