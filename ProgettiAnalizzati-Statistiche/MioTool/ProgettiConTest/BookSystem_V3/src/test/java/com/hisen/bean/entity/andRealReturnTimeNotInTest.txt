package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

public class andRealReturnTimeNotInTest {
    
    @Test
    public void testAndRealReturnTimeNotIn() {
        // Test input values
        List<Date> values = Arrays.asList(new Date(), new Date());
        
        // Create instance of AppointmentExample
        AppointmentExample example = new AppointmentExample();
        
        // Call method under test
        Criteria result = example.andRealReturnTimeNotIn(values);
        
        // Perform assertions
        assertNotNull(result);
        // Add more assertions here as needed
        // Example: assertEquals(expectedValue, result.getXXX());
    }
}
