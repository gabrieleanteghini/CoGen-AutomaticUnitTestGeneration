package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserNumberBetweenTest {
    
    private final AppointmentExample example = new AppointmentExample();
    
    @Test
    public void testAndUserNumberBetween() {
        Integer value1 = 1;
        Integer value2 = 10;
        
        Criteria result = example.andUserNumberBetween(value1, value2);
        
        assertNotNull(result);
        // Add additional assertions here as needed
    }
}
