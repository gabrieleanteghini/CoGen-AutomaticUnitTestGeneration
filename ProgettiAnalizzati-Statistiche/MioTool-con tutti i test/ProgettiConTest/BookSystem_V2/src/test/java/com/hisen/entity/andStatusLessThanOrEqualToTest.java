package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andStatusLessThanOrEqualToTest {

    private AppointmentExample appointmentExample;
    private AppointmentExample.Criteria criteria;

    @Before
    public void setUp() {
        appointmentExample = new AppointmentExample();
        criteria = appointmentExample.new Criteria();        
    }

    @Test
    void testAndStatusLessThanOrEqualTo() {
        int value = 5; // Set the desired value for testing

        AppointmentExample.Criteria result = criteria.andStatusLessThanOrEqualTo(value);

        // Assertions
        assertSame(criteria, result);
        // Additional assertions can be added based on your specific requirements
        // For example:
        // assertEquals(value, criteria.getStatus());
    }
}
