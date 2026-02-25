package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.Date;

public class andExpectReturnTimeLessThanOrEqualToTest {

    private AppointmentExample example;

    @Before
    public void setUp() {
        example = new AppointmentExample();
    }

    @Test
    public void testAndExpectReturnTimeLessThanOrEqualTo() {
        Date value = new Date();
        AppointmentExample.Criteria criteria = example.andExpectReturnTimeLessThanOrEqualTo(value);

        // Assertion statements
        assertNotNull(criteria);
        // Add more assertions if necessary
    }

    @Test
    public void testAndExpectReturnTimeLessThanOrEqualToWhenValueIsNull() {
        AppointmentExample.Criteria criteria = example.andExpectReturnTimeLessThanOrEqualTo(null);

        // Assertion statements
        assertNotNull(criteria);
        // Add more assertions if necessary
    }
}
