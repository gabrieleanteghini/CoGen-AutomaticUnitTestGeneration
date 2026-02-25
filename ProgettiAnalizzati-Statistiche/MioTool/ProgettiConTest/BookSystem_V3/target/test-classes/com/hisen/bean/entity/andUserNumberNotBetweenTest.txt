package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class andUserNumberNotBetweenTest {

    @Test
    public void testAndUserNumberNotBetween() {
        // Generate input values for the test
        Integer value1 = 10;
        Integer value2 = 20;

        // Create an instance of AppointmentExample
        AppointmentExample appointmentExample = new AppointmentExample();

        // Call the method being tested
        Criteria result = appointmentExample.andUserNumberNotBetween(value1, value2);

        // Validate the result
        assertNotNull(result); // Check that the returned object is not null
    }
}
