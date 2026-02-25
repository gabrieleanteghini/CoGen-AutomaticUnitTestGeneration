package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import java.sql.Date;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Appointment;

public class setStatusTest {
    
    private Appointment appointment;
    
    @Before
    public void setUp() {
        appointment = new Appointment();
    }
    
    @Test
    public void testSetStatus() {
        Integer status = 1;
        
        appointment.setStatus(status);
        
        assertEquals(status, appointment.getStatus());
    }
    
    @Test
    public void testSetStatus_NullStatus() {
        appointment.setStatus(null);
        
        assertNull(appointment.getStatus());
    }
    
    @Test
    public void testSetStatus_NegativeStatus() {
        Integer status = -1;
        
        appointment.setStatus(status);
        
        assertEquals(status, appointment.getStatus());
    }
    
    @Test
    public void testSetStatus_MaxStatus() {
        Integer status = Integer.MAX_VALUE;
        
        appointment.setStatus(status);
        
        assertEquals(status, appointment.getStatus());
    }
}
