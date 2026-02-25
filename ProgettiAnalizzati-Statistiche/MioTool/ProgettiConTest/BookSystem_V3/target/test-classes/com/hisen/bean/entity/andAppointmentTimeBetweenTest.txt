package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.Date;

public class andAppointmentTimeBetweenTest {

    private AppointmentExample appointmentExample;

    @Before
    public void setUp() {
        appointmentExample = new AppointmentExample();
    }

    @Test
    public void testAndAppointmentTimeBetween() {
        Date value1 = new Date();
        Date value2 = new Date();

        Criteria result = appointmentExample.andAppointmentTimeBetween(value1, value2);

        assertNotNull(result);
        // Add additional assertions here as needed
    }

}
