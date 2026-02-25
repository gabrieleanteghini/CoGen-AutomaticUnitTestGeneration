package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;


public class andIdGreaterThanTest {

    private AppointmentExample appointmentExample;

    @Before
    public void setUp() {
        appointmentExample = new AppointmentExample();
    }

    @Test
    public void testAndIdGreaterThan() {
        Criteria criteria = appointmentExample.andIdGreaterThan(10);
        assertNotNull(criteria);
        // Add additional assertions if necessary
    }

}
