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

public class setExpectReturnTimeTest {

    private Appointment appointment;

    @Before
    public void setUp() {
        appointment = new Appointment();
    }

    @Test
    public void testSetExpectReturnTime() {
        Date expectReturnTime = new Date(0);
        appointment.setExpectReturnTime(expectReturnTime);
        assertEquals(expectReturnTime, appointment.getExpectReturnTime());
    }
}
