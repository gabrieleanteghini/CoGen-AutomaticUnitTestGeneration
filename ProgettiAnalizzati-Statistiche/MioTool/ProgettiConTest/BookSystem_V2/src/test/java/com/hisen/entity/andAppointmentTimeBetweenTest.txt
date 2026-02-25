package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.AppointmentExample.Criteria;
import com.hisen.entity.Book;

import java.util.Date;

public class andAppointmentTimeBetweenTest {

    private AppointmentExample appointmentExample;

    @Before
    public void setup() {
        appointmentExample = new AppointmentExample();
    }

    @Test
    public void testAndAppointmentTimeBetween() {
        Date value1 = new Date();
        Date value2 = new Date();
        
        // Test the method and assert the result
        Criteria result = appointmentExample.andAppointmentTimeBetween(value1, value2);
        assertNotNull(result);
        assertEquals(appointmentExample, result);
    }
}
