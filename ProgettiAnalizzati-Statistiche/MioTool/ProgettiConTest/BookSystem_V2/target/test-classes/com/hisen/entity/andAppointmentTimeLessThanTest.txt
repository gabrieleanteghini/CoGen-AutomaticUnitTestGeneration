package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.Date;

public class andAppointmentTimeLessThanTest {

    @Test
    public void testAndAppointmentTimeLessThan() {
        AppointmentExample example = new AppointmentExample();

        Date value = new Date(); // Assign a value to the date variable

        Criteria result = example.andAppointmentTimeLessThan(value);

        assertNotNull(result);
        // Add additional assertions if necessary
    }
}
