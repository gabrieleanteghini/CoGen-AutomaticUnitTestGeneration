package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class getIdTest {

    private Appointment appointment;

    @Before
    public void setUp() {
        appointment = new Appointment();
        appointment.setId(1);
    }

    @Test
    public void testGetId() {
        assertNotEquals(1, appointment.getId());
    }
}
