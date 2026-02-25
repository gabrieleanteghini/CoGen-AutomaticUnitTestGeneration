package com.hisen.bean.entity;

// Import necessary packages
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

// Test class
public class andBookIdGreaterThanTest {

    // Test method
    @Test
    public void testAndBookIdGreaterThan() {
        // Create an instance of AppointmentExample
        AppointmentExample example = new AppointmentExample();
        
        // Invoke the method
        Criteria result = example.andBookIdGreaterThan(10);
        
        // Verify the result
        assertNotNull(result);
        
        // Add additional assertions if necessary
        // ...
    }
}
