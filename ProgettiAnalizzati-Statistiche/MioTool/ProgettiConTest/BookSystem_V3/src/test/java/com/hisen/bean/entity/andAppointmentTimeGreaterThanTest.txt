package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andAppointmentTimeGreaterThanTest {

    private AppointmentExample example;

    @Before
    public void setUp() {
        example = new AppointmentExample();
    }

    @Test
    public void testAndAppointmentTimeGreaterThan() {
        // Test with a valid date value
        Date value = new Date();
        Criteria result = example.andAppointmentTimeGreaterThan(value);
        assertNotNull(result);
        // Add your assertion here for the test case

        // Test with a null date value
        value = null;
        result = example.andAppointmentTimeGreaterThan(value);
        assertNotNull(result);
        // Add your assertion here for the test case
    }
}
