package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class andAppointmentTimeInTest {
    
    private AppointmentExample appointmentExample;
    private AppointmentExample.Criteria criteria;
    
    @Before
    public void setUp() {
        appointmentExample = new AppointmentExample();
        criteria = appointmentExample.new Criteria();
    }
    
    @Test
    public void testAndAppointmentTimeIn() {
        List<Date> values = new ArrayList<>();
        // add test values
        
        AppointmentExample.Criteria result = criteria.andAppointmentTimeIn(values);
        
        // add assertions for the result
        
        assertNotNull(result);
    }
}
