package com.hisen.dao.form;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class toStringTest {

    @Test
    public void testToString() {
        AppointmentForm appointmentForm = new AppointmentForm();
        String holdDay = "2021-01-01";
        appointmentForm.setHoldDay(holdDay);

        String expected = "AppointmentForm{holdDay='" + holdDay + "'}";
        String actual = appointmentForm.toString();

        assertEquals(expected, actual);
    }
    
    @Test
    public void testToString_withNullHoldDay() {
        AppointmentForm appointmentForm = new AppointmentForm();
        String expected = "AppointmentForm{holdDay='null'}";
        String actual = appointmentForm.toString();
        assertEquals(expected, actual);
    }

    @Test
    public void testToString_withEmptyHoldDay() {
        AppointmentForm appointmentForm = new AppointmentForm();
        appointmentForm.setHoldDay("");
        String expected = "AppointmentForm{holdDay=''}";
        String actual = appointmentForm.toString();
        assertEquals(expected, actual);
    }

    @Test
    public void testToString_withHoldDayContainingSpecialCharacters() {
        AppointmentForm appointmentForm = new AppointmentForm();
        String holdDay = "2021-01-01, time: 10:00 AM";
        appointmentForm.setHoldDay(holdDay);
        String expected = "AppointmentForm{holdDay='" + holdDay + "'}";
        String actual = appointmentForm.toString();
        assertEquals(expected, actual);
    }

    @Test
    public void testToString_withHoldDayContainingQuotes() {
        AppointmentForm appointmentForm = new AppointmentForm();
        String holdDay = "2021-01-01 \"special\" day";
        appointmentForm.setHoldDay(holdDay);
        String expected = "AppointmentForm{holdDay='" + holdDay + "'}";
        String actual = appointmentForm.toString();
        assertEquals(expected, actual);
    }
}
