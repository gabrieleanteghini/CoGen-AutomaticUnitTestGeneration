package com.hisen.dao.form;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class getHoldDayTest {

    private AppointmentForm appointmentForm;

    @Before
    public void setUp() {
        appointmentForm = new AppointmentForm();
    }

    @Test
    public void testGetHoldDay() {
        appointmentForm.setHoldDay("Monday");
        assertEquals("Monday", appointmentForm.getHoldDay());
    }
}
