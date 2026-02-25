package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.Date;

public class andRealReturnTimeBetweenTest {
    
    @Test
    public void testAndRealReturnTimeBetween() {
        AppointmentExample appointmentExample = new AppointmentExample();
        Criteria criteria = appointmentExample.andRealReturnTimeBetween(new Date(), new Date());
        
        // Assertion statements
        assertNotNull(criteria);
        // Add more assertions as needed
        
        // Continue with other test cases as needed
    }
}
