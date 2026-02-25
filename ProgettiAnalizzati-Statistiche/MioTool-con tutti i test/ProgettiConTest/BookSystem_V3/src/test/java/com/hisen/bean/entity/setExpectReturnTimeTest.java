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

public class setExpectReturnTimeTest {

    @Test
    public void testSetExpectReturnTime() {
        Appointment appointment = new Appointment();
        
        // Test value before setting
        assertNull(appointment.getExpectReturnTime());
        
        // Set the value
        Date expectReturnTime = new Date(0);
        appointment.setExpectReturnTime(expectReturnTime);
        
        // Test value after setting
        assertEquals(expectReturnTime, appointment.getExpectReturnTime());
    }

}
