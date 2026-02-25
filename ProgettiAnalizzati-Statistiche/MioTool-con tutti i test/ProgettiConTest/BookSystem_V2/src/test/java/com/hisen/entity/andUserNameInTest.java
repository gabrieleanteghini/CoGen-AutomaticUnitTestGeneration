package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class andUserNameInTest {
    
    @Test
    public void testAndUserNameIn() {
        // Create an instance of UserExample
        UserExample userExample = new UserExample();
        
        // Create a list of values
        List<String> values = Arrays.asList("value1", "value2", "value3");
        
        // Call the method
        Criteria result = userExample.andUserNameIn(values);
        
        // Assert that the result is of type Criteria
        assertTrue(result instanceof Criteria);
        
        // Add additional assertions here if necessary
    }
}
