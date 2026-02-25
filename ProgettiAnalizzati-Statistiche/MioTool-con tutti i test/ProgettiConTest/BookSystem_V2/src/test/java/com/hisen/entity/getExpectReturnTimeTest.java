package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Appointment;
import com.hisen.entity.Book;

import java.util.Date;

public class getExpectReturnTimeTest {

    private Appointment appointment;

    @Before
    public void setUp() {
        appointment = new Appointment();
    }

    @Test
    public void testGetExpectReturnTime() {
        Date expected = null;
        Date result = appointment.getExpectReturnTime();
        assertEquals(expected, result);
    }

    @Test
    public void testSetExpectReturnTime() {
        Date expected = new Date();
        appointment.setExpectReturnTime(expected);
        Date result = appointment.getExpectReturnTime();
        assertEquals(expected, result);
    }

    @Test
    public void testGetExpectReturnTimeWithNonNullValue() {
        Date expected = new Date();
        appointment.setExpectReturnTime(expected);
        Date result = appointment.getExpectReturnTime();
        assertEquals(expected, result);
    }
}
