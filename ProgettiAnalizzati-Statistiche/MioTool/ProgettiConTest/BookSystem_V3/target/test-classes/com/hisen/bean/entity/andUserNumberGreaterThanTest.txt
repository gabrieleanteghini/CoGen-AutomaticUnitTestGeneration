package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserNumberGreaterThanTest {
  
    @Test
    public void testAndUserNumberGreaterThan() {
        AppointmentExample appointmentExample = new AppointmentExample();
        Criteria criteria = appointmentExample.andUserNumberGreaterThan(5);
        
        // Assert statements
        // Example:
        // assertEquals(expectedValue, actualValue);
    }
    
}
