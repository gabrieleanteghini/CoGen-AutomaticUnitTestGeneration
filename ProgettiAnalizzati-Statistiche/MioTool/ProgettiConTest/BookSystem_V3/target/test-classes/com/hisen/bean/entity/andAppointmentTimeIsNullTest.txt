package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import com.hisen.bean.entity.AppointmentExample.Criteria;

public class andAppointmentTimeIsNullTest {

    @Test
    public void testAndAppointmentTimeIsNull() {
        AppointmentExample appointmentExample = new AppointmentExample();
        Criteria criteria = appointmentExample.andAppointmentTimeIsNull();

        // Write your assertions here
        // Example:
        // assertNotNull(criteria);
        // assertTrue(criteria.someMethod());
    }

}
