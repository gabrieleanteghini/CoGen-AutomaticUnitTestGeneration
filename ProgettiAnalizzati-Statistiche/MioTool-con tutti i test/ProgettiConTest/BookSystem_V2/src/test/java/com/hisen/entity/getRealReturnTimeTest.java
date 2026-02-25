package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;

import java.sql.Date;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Appointment;
import com.hisen.entity.Book;

public class getRealReturnTimeTest {

    Appointment appointment;

    @Before
    public void setUp() {
        appointment = new Appointment();
        appointment.setRealReturnTime(null);
    }

    @Test
    public void testGetRealReturnTime_Null() {
        assertNull(appointment.getRealReturnTime());
    }

    @Test
    public void testGetRealReturnTime_NotNull() {
        appointment.setRealReturnTime(new Date(0));
        assertNotNull(appointment.getRealReturnTime());
    }
}
