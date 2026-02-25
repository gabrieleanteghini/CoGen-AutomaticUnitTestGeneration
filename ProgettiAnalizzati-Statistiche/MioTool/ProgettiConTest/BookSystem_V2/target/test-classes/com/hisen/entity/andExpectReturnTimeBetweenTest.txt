package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.Date;

public class andExpectReturnTimeBetweenTest {
    private AppointmentExample appointmentExample;
    
    @Before
    void setUp() {
        appointmentExample = new AppointmentExample();
    }
    
    @Test
    void testAndExpectReturnTimeBetween() {
        Date value1 = new Date(); // set value1 to an appropriate date
        Date value2 = new Date(); // set value2 to an appropriate date
        
        Criteria result = appointmentExample.andExpectReturnTimeBetween(value1, value2);
        
        assertNotNull(result);
        
        assertThrows(IllegalArgumentException.class, () -> {
            appointmentExample.andExpectReturnTimeBetween(null, value2);
        });
        
        assertThrows(IllegalArgumentException.class, () -> {
            appointmentExample.andExpectReturnTimeBetween(value1, null);
        });
        
        assertThrows(IllegalArgumentException.class, () -> {
            appointmentExample.andExpectReturnTimeBetween(null, null);
        });
        
        Date futureDate = new Date(System.currentTimeMillis() + 100000000); // set a future date
        assertThrows(IllegalArgumentException.class, () -> {
            appointmentExample.andExpectReturnTimeBetween(futureDate, value1);
        });
    }
}
