package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.Date;

public class andAppointmentTimeLessThanOrEqualToTest {

    private AppointmentExample example;
    private Criteria criteria;

    @Before
    public void setUp() {
        example = new AppointmentExample();
        criteria = new Criteria();
    }

    @Test
    public void testAndAppointmentTimeLessThanOrEqualTo() {
        Date value = new Date();

        example.andAppointmentTimeLessThanOrEqualTo(value);

        assertEquals("appointment_time <=", criteria.getCondition());
        assertEquals(value, criteria.getValue());
        assertEquals("appointmentTime", criteria.getField());
        assertEquals(criteria, example);
    }
}
