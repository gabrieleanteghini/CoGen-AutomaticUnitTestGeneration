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

public class getUserNumberTest {

    private Appointment appointment;

    @Before
    public void setUp() {
        appointment = new Appointment();
    }

    @Test
    public void testGetUserNumber() {
        Integer userNumber = 123;
        appointment.setUserNumber(userNumber);
        Integer retrievedUserNumber = appointment.getUserNumber();
        assertEquals(userNumber, retrievedUserNumber);
    }

}
