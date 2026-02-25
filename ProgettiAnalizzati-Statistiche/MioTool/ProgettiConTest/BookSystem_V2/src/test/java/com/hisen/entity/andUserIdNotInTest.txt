package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserIdNotInTest {
    
    @Test
    public void testAndUserIdNotIn() {
        UserExample userExample = new UserExample();
        List<Integer> values = Arrays.asList(1, 2, 3);
        Criteria result = userExample.andUserIdNotIn(values);
        
        // Add assertions here for the expected behavior
        
        // Example assertion:
        // assertEquals("expectedValue", result.getColumnName());
    }
    
}
