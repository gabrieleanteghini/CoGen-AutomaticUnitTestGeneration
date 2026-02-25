package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andAppointmentTimeIsNullTest {
    
    private static Criteria criteria;

    @Before
    public void setUp() {
        criteria = new AppointmentExample.Criteria();
    }

    @Test
    public void andAppointmentTimeIsNull_ShouldAddCriterion() {
        criteria.andAppointmentTimeIsNull();
        // Add your assertion here
        
        // Example assertion
        assertEquals("appointment_time is null", criteria.getCriterion());
    }
}
