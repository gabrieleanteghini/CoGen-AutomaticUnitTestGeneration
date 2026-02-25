package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andAppointmentTimeNotEqualToTest {

    @Test
    public void testAndAppointmentTimeNotEqualTo() {
        AppointmentExample.Criteria criteria = new AppointmentExample.Criteria();
        Date value = new Date();

        // Call the method being tested
        AppointmentExample.Criteria result = criteria.andAppointmentTimeNotEqualTo(value);

        // Perform assertions on the result
        // ...

        // Optional: Additional assertions for verifying the state of the object after the method call
        // ...
    }

}
