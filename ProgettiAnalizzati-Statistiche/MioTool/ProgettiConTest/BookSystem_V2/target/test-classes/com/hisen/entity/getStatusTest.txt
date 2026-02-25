package com.hisen.entity;

// Import necessary classes
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;

import org.aspectj.lang.annotation.Before;
import org.junit.Test;

public class getStatusTest {

    // Create an instance of the Appointment class
    private Appointment appointment;

    // Initialize the Appointment instance before each test
    @Before
    public void setUp() {
        appointment = new Appointment();
    }

    // Test the getStatus() method
    @Test
    public void testGetStatus() {
        // Set the value for the status field
        appointment.setStatus(1);

        // Get the status value using the getStatus() method
        Integer status = appointment.getStatus();

        // Assert that the returned value is equal to the expected value
        assertEquals(1, status);
    }
}
