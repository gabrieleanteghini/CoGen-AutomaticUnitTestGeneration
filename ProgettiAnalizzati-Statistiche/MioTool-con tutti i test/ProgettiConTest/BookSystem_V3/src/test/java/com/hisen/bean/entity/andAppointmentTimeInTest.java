package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class andAppointmentTimeInTest {

    @Test
    public void testAndAppointmentTimeIn() {
        AppointmentExample.Criteria criteria = new AppointmentExample.Criteria();
        List<Date> values = new ArrayList<>();
        Date date1 = new Date();
        Date date2 = new Date();
        values.add(date1);
        values.add(date2);
        
        AppointmentExample.Criteria result = criteria.andAppointmentTimeIn(values);
        
        assertNotNull(result);
        assertSame(criteria, result);
        assertEquals(values, criteria.values);
        assertEquals("appointment_time in", criteria.type);
    }
}
