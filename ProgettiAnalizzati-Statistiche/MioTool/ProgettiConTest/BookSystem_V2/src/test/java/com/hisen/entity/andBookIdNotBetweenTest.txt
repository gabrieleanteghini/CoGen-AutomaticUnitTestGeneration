package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andBookIdNotBetweenTest {

    @Test
    public void testAndBookIdNotBetween() {
        // Initialize test data
        AppointmentExample appointmentExample = new AppointmentExample();
        Integer value1 = 10;
        Integer value2 = 20;
        
        // Perform the method call
        Criteria result = appointmentExample.andBookIdNotBetween(value1, value2);
        
        // Verify the expected results
        assertEquals(appointmentExample, result);
        // Add additional assertions as needed
        
        // Cleanup or reset any state if necessary
        // ...
    }
}
