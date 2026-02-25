package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Appointment;

public class setIdTest {
    
    private Appointment appointment;
    
    @Before
    public void setUp() {
        appointment = new Appointment();
    }
    
    @Test
    public void testSetId() {
        // Test with positive integer
        Integer id = 1;
        appointment.setId(id);
        assertEquals(id, appointment.getId());
        
        // Test with zero
        id = 0;
        appointment.setId(id);
        assertEquals(id, appointment.getId());
        
        // Test with negative integer
        id = -1;
        appointment.setId(id);
        assertEquals(id, appointment.getId());
    }
}
