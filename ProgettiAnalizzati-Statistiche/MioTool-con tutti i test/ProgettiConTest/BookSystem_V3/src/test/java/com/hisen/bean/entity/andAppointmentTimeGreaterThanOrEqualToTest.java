package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andAppointmentTimeGreaterThanOrEqualToTest {

    @Test
    public void testAndAppointmentTimeGreaterThanOrEqualTo() {
        AppointmentExample example = new AppointmentExample();
        Criteria result = example.andAppointmentTimeGreaterThanOrEqualTo(new Date());
        // Add assertions here
        assertNotNull(result);
    }

    // Add additional tests here if needed

}
