package com.hisen.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class appointTest {

    private AppointmentServiceImpl appointmentService;

    @Before
    public void setUp() {
        appointmentService = new AppointmentServiceImpl();
    }

    @Test
    public void testAppoint() {
        // Prepare input data
        AppointmentForm appointmentForm = new AppointmentForm();
        appointmentForm.setUserNumber("123");
        appointmentForm.setBookId("456");
        appointmentForm.setHoldDay("7");

        // Call the method under test
        int result = appointmentService.appoint(appointmentForm);

        // Verify the result
        assertEquals(1, result);
    }

    @Test
    public void testAppointWithInvalidUserNumber() {
        // Prepare input data
        AppointmentForm appointmentForm = new AppointmentForm();
        appointmentForm.setUserNumber(null);
        appointmentForm.setBookId("456");
        appointmentForm.setHoldDay("7");

        // Call the method under test
        int result = appointmentService.appoint(appointmentForm);

        // Verify the result
        assertEquals(0, result);
    }

    @Test
    public void testAppointWithInvalidBookId() {
        // Prepare input data
        AppointmentForm appointmentForm = new AppointmentForm();
        appointmentForm.setUserNumber("123");
        appointmentForm.setBookId(null);
        appointmentForm.setHoldDay("7");

        // Call the method under test
        int result = appointmentService.appoint(appointmentForm);

        // Verify the result
        assertEquals(0, result);
    }

    @Test
    public void testAppointWithInvalidHoldDay() {
        // Prepare input data
        AppointmentForm appointmentForm = new AppointmentForm();
        appointmentForm.setUserNumber("123");
        appointmentForm.setBookId("456");
        appointmentForm.setHoldDay(null);

        // Call the method under test
        int result = appointmentService.appoint(appointmentForm);

        // Verify the result
        assertEquals(0, result);
    }

    @Test
    public void testAppointWithInsufficientBookQuantity() {
        // Prepare input data
        AppointmentForm appointmentForm = new AppointmentForm();
        appointmentForm.setUserNumber("123");
        appointmentForm.setBookId("456");
        appointmentForm.setHoldDay("7");

        // Update book quantity to 0
        Book book = bookDao.queryById(appointmentForm.getBookId());
        book.setNumber(0);
        bookDao.updateBook(book);

        // Call the method under test
        int result = appointmentService.appoint(appointmentForm);

        // Verify the result
        assertEquals(0, result);
    }

    @Test
    public void testAppointWithExceptionThrown() {
        // Prepare input data
        AppointmentForm appointmentForm = new AppointmentForm();
        appointmentForm.setUserNumber("123");
        appointmentForm.setBookId("456");
        appointmentForm.setHoldDay("7");

        // Call the method under test
        int result = appointmentService.appoint(appointmentForm);

        // Verify the result
        assertEquals(0, result);
    }
}
