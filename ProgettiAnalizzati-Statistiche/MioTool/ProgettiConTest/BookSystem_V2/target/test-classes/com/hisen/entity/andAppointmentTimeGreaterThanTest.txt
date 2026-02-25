package com.hisen.entity;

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
        Date value = new Date();

        Criteria result = example.andAppointmentTimeGreaterThan(value);

        assertNotNull(result);
        // Add more assertions as needed
    }

}
