package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andAppointmentTimeNotInTest {

    @Test
    public void testAndAppointmentTimeNotIn() {
        AppointmentExample example = new AppointmentExample();
        Criteria result = example.andAppointmentTimeNotIn(null);
        assertNull(result);
        
        List<Date> values = new ArrayList<>();
        values.add(new Date());
        result = example.andAppointmentTimeNotIn(values);
        assertNotNull(result);
    }
}
