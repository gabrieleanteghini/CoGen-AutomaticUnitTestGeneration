package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andIdLessThanOrEqualToTest {
    
    @Test
    void testAndIdLessThanOrEqualTo() {
        AppointmentExample example = new AppointmentExample();
        Criteria result = example.andIdLessThanOrEqualTo(10);
        
        assertNotNull(result);  // Verify that the result is not null
        // Add additional assertions for the desired behavior of the method
    }
    
}
