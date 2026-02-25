package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserNumberNotBetweenTest {

    AppointmentExample appointmentExample;

    @Before
    public void setUp() {
        appointmentExample = new AppointmentExample();
    }

    @Test
    public void testAndUserNumberNotBetween() {
        Integer value1 = 5;
        Integer value2 = 10;
        Criteria result = appointmentExample.andUserNumberNotBetween(value1, value2);
        assertNotNull(result);
        // Additional assertions here if necessary
    }
}
