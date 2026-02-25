package com.hisen.bean.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import java.sql.Date;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import com.hisen.bean.entity.Appointment;
import com.hisen.bean.entity.AppointmentExample.Criteria;

public class setUserNumberTest {
    
    private Appointment appointment;
    
    @Before
    public void setUp() {
        appointment = new Appointment();
    }
    
    @Test
    public void testSetUserNumber() {
        // Test with positive userNumber
        Integer userNumber = 10;
        appointment.setUserNumber(userNumber);
        assertEquals(userNumber, appointment.getUserNumber());
        
        // Test with zero userNumber
        userNumber = 0;
        appointment.setUserNumber(userNumber);
        assertEquals(userNumber, appointment.getUserNumber());
        
        // Test with negative userNumber
        userNumber = -10;
        appointment.setUserNumber(userNumber);
        assertEquals(userNumber, appointment.getUserNumber());
    }
    
}
