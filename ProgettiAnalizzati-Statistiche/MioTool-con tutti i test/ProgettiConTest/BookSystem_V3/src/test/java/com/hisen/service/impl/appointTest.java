package com.hisen.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import static org.mockito.Mockito.*;

public class appointTest {

    private AppointmentServiceImpl appointmentService;
    private BookDao bookDao;

    @Before
    public void setUp() {
        appointmentService = new AppointmentServiceImpl();
        bookDao = mock(BookDao.class);
        appointmentService.setBookDao(bookDao);
    }

    @Test
    public void testAppoint() {
        AppointmentRequest appointmentRequest = new AppointmentRequest();
        int expectedResult = 0; // Update with the expected result

        int result = appointmentService.appoint(appointmentRequest);

        assertEquals(expectedResult, result);
    }

    @Test
    public void testAppoint_ValidRequest_ReturnsPositiveNumber() {
        AppointmentRequest appointmentRequest = new AppointmentRequest();
        int result = appointmentService.appoint(appointmentRequest);
        assertTrue(result > 0);
    }

    @Test
    public void testAppoint_NullUserNumber_ThrowsException() {
        AppointmentRequest appointmentRequest = new AppointmentRequest();
        appointmentRequest.setUserNumber(null);
        assertThrows(NullPointerException.class, () -> appointmentService.appoint(appointmentRequest));
    }

    @Test
    public void testAppoint_NullBookId_ThrowsException() {
        AppointmentRequest appointmentRequest = new AppointmentRequest();
        appointmentRequest.setBookId(null);
        assertThrows(NullPointerException.class, () -> appointmentService.appoint(appointmentRequest));
    }

    @Test
    public void testAppoint_InsufficientBookQuantity_ReturnsZero() {
        AppointmentRequest appointmentRequest = new AppointmentRequest();
        int initialBookQuantity = 0;
        Book book = new Book();
        book.setNumber(initialBookQuantity);
        when(bookDao.queryById(anyInt())).thenReturn(book);

        int result = appointmentService.appoint(appointmentRequest);

        assertEquals(0, result);
        verify(bookDao, never()).updateBook(any(Book.class));
    }

    @Test
    public void testAppoint_ValidRequest_UpdatesBookQuantity() {
        AppointmentRequest appointmentRequest = new AppointmentRequest();
        int initialBookQuantity = 1;
        Book book = new Book();
        book.setNumber(initialBookQuantity);
        when(bookDao.queryById(anyInt())).thenReturn(book);

        int result = appointmentService.appoint(appointmentRequest);

        assertEquals(initialBookQuantity - 1, book.getNumber());
        verify(bookDao).updateBook(book);
    }
}
