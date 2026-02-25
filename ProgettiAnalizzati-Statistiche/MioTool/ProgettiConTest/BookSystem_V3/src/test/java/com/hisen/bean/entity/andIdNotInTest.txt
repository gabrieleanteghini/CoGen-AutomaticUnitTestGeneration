package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andIdNotInTest {
    
    @Test
    public void testAndIdNotIn() {
        // Create an instance of UserInfoExample
        UserInfoExample example = new UserInfoExample();
        
        // Create a list of values
        List<Integer> values = new ArrayList<>();
        values.add(1);
        values.add(2);
        values.add(3);
        
        // Call the andIdNotIn method
        Criteria result = example.andIdNotIn(values);
        
        // Verify the result
        assertNotNull(result);
        
        // Verify that the method updated the state of the example object correctly
        // (you might want to add additional assertions here depending on the implementation)
        // ...
    }
    
}
