package com.hisen.service.impl;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Before;
import org.junit.jupiter.api.Test;

public class returnBookTest {

    private AppointmentServiceImpl appointmentServiceImpl;
    private Appointment appointment;

    @Before
    void setUp() {
        appointmentServiceImpl = new AppointmentServiceImpl();
        appointment = new Appointment();
        // Set the required fields for the appointment
        appointment.setUserNumber(123);
        appointment.setBookId(456);
    }

    @Test
    void testReturnBookWhenAppointmentExists() {
        int result = appointmentServiceImpl.returnBook(appointment);
        // Assert that the return value is as expected
        assertEquals(1, result);
    }

    @Test
    void testReturnBookWhenAppointmentDoesNotExist() {
        // Modify the appointment's user number and book ID,
        // so that it does not exist in the database
        appointment.setUserNumber(789);
        appointment.setBookId(101112);

        int result = appointmentServiceImpl.returnBook(appointment);
        // Assert that the return value is as expected
        assertEquals(0, result);
    }

    @Test
    void testReturnBookWhenAppointmentStatusIsAlreadyReturned() {
        appointment.setUserNumber(123);
        appointment.setBookId(456);
        // Change the status of the appointment to 1 (already returned)
        appointment.setStatus(1);

        int result = appointmentServiceImpl.returnBook(appointment);
        // Assert that the return value is as expected
        assertEquals(0, result);
    }

    @Test
    void testReturnBookWhenAppointmentStatusIsInvalid() {
        appointment.setUserNumber(123);
        appointment.setBookId(456);
        // Change the status of the appointment to an invalid value
        appointment.setStatus(2);

        int result = appointmentServiceImpl.returnBook(appointment);
        // Assert that the return value is as expected
        assertEquals(0, result);
    }

    @Test
    void testReturnBookWhenUserNumberIsNull() {
        appointment.setUserNumber(null);
        appointment.setBookId(456);

        int result = appointmentServiceImpl.returnBook(appointment);
        // Assert that the return value is as expected
        assertEquals(0, result);
    }

    @Test
    void testReturnBookWhenBookIdIsNull() {
        appointment.setUserNumber(123);
        appointment.setBookId(null);

        int result = appointmentServiceImpl.returnBook(appointment);
        // Assert that the return value is as expected
        assertEquals(0, result);
    }
}
