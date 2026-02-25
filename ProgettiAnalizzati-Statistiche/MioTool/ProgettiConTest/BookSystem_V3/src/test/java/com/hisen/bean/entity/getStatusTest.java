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

public class getStatusTest {

    private Appointment appointment;

    @Before
    public void setUp() {
        appointment = new Appointment();
    }

    @Test
    public void testGetStatus() {
        // Set up test data
        Integer expectedStatus = 1;
        appointment.setStatus(expectedStatus);

        // Perform the method being tested
        Integer actualStatus = appointment.getStatus();

        // Assert the return value
        assertEquals(expectedStatus, actualStatus);
    }
}
