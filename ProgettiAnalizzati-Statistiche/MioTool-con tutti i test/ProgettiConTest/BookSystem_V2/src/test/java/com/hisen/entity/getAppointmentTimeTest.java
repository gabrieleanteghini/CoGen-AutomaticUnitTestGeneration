package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Appointment;

public class getAppointmentTimeTest {
    
    private Appointment appointment;
    
    @Before
    public void setUp() {
        appointment = new Appointment();
    }
    
    @Test
    public void testGetAppointmentTime() {
        assertNull(appointment.getAppointmentTime());
    }
    
    @After
    public void tearDown() {
        appointment = null;
    }
}
