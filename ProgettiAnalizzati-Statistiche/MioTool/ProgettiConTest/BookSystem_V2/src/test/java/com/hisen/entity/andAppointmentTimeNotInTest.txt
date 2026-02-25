package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andAppointmentTimeNotInTest {

    @Test
    public void testAndAppointmentTimeNotIn() {
        AppointmentExample.Criteria criteria = new AppointmentExample.Criteria();
        List<Date> values = Arrays.asList(new Date(), new Date());

        AppointmentExample.Criteria result = criteria.andAppointmentTimeNotIn(values);

        assertNotNull(result);
        // Add assertions for the expected behavior of the method
        // ...
    }
}
