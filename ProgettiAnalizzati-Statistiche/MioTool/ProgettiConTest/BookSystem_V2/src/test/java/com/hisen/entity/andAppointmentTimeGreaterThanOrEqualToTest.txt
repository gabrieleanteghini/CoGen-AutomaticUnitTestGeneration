package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andAppointmentTimeGreaterThanOrEqualToTest {

    @Test
    public void testAndAppointmentTimeGreaterThanOrEqualTo() {
        // Test input
        Date value = new Date();

        // Create an instance of the AppointmentExample class
        AppointmentExample example = new AppointmentExample();

        // Call the method being tested
        Criteria criteria = example.andAppointmentTimeGreaterThanOrEqualTo(value);

        // Assert the result
        assertNotNull(criteria);
        assertEquals("appointment_time >=", criteria.getCondition());
        assertEquals(value, criteria.getValue());
        assertEquals("appointmentTime", criteria.getProperty());
    }
}
