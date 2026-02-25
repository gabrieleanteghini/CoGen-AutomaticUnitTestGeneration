package com.hisen.bean.entity;

// Import necessary classes
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andRealReturnTimeIsNotNullTest {
    
    // Test for andRealReturnTimeIsNotNull()
    @Test
    public void testAndRealReturnTimeIsNotNull() {
        // Create an instance of AppointmentExample
        AppointmentExample example = new AppointmentExample();
        
        // Call the method andRealReturnTimeIsNotNull()
        Criteria criteria = example.andRealReturnTimeIsNotNull();
        
        // Assert that the method returns an instance of Criteria
        assertNotNull(criteria);
        
        // Write additional tests if necessary
    }
    
    // Write additional tests if necessary
    
}
