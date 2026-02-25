package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andRealReturnTimeLessThanOrEqualToTest {

    @Test
    public void andRealReturnTimeLessThanOrEqualTo_Test() {
        // Test input
        Date value = new Date();
        
        // Create an instance of the class to test
        AppointmentExample example = new AppointmentExample();
        
        // Invoke the method being tested
        Criteria result = example.andRealReturnTimeLessThanOrEqualTo(value);
        
        // Assert the result
        assertNotNull(result);
        //... add more assertions if needed
        
        // Additional clean-up or verification code if needed
        // ...
    }
}
