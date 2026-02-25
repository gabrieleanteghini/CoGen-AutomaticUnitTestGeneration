package com.hisen.bean.entity;

// your code
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserNumberBetweenTest {
    
    private AppointmentExample example;
    
    @Before
    void setUp() {
        example = new AppointmentExample();
    }
    
    @Test
    void testAndUserNumberBetween() {
        Integer value1 = 10;
        Integer value2 = 20;
        Criteria result = example.andUserNumberBetween(value1, value2);
        
        // Replace with your assertions
        assertNotNull(result);
        // Add additional assertions as needed
    }
    
    // Add more test methods as needed
    
}
