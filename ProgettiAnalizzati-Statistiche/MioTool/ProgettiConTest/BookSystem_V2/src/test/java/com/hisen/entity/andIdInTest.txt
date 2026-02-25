package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.Arrays;
import java.util.List;

public class andIdInTest {
    
    private AppointmentExample appointmentExample;
    
    @Before
    public void setup() {
        appointmentExample = new AppointmentExample();
    }
    
    @Test
    public void testAndIdIn() {
        List<Integer> values = Arrays.asList(1, 2, 3);
        
        Criteria result = appointmentExample.andIdIn(values);
        
        assertNotNull(result);
        
        // Add more assertions here, if needed
    }
}
