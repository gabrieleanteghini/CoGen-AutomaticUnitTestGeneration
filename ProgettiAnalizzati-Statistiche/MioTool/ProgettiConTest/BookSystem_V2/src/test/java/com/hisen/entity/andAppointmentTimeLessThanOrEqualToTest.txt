package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andAppointmentTimeLessThanOrEqualToTest {

    private AppointmentExample appointmentExample;

    @Before
    public void setUp() {
        appointmentExample = new AppointmentExample();
    }

    @Test
    public void testAndAppointmentTimeLessThanOrEqualTo() {
        // Test value
        Date value = new Date();

        // Call the method
        Criteria result = appointmentExample.andAppointmentTimeLessThanOrEqualTo(value);

        // Verify the result
        assertNotNull(result);
        // Add more assertions if needed
    }
}
