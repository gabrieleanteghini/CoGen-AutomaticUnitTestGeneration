package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.AppointmentExample;
import com.hisen.entity.Book;

public class AppointmentExampleTest {

    @Test
    public void testAppointmentExample() {
        AppointmentExample appointmentExample = new AppointmentExample();

        assertNotNull(appointmentExample);
        assertNotNull(appointmentExample.getOredCriteria());
        assertEquals(0, appointmentExample.getOredCriteria().size());

        // Add more assertions if necessary
    }
}
