package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;

import java.sql.Date;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Appointment;

public class setAppointmentTimeTest {

    private Appointment appointment;

    @Before
    public void setUp() {
        appointment = new Appointment();
    }

    @Test
    public void setAppointmentTime_validInput_success() {
        // Arrange
        Date appointmentTime = new Date(0);

        // Act
        appointment.setAppointmentTime(appointmentTime);

        // Assert
        assertEquals(appointmentTime, appointment.getAppointmentTime());
    }
}
