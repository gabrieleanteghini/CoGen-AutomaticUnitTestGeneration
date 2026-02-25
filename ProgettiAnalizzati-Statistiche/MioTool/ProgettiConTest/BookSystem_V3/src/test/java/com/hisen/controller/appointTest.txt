package com.hisen.controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

import com.hisen.bean.request.AppointmentRequest;
import com.hisen.bean.entity.Appointment;
import com.hisen.service.AppointmentService;
import org.junit.jupiter.api.*;

public class appointTest {
    
    private AppointmentService appointmentService;
    private AppointmengtController appointmengtController;
    
    @Before
    void setUp() {
        appointmentService = new AppointmentService();
        appointmengtController = new AppointmengtController();
        appointmengtController.setAppointmentService(appointmentService);
    }

    @Test
    @DisplayName("appoint should return success message if appointment is successful")
    void testAppointSuccessful() {
        // Arrange
        int bookId = 103;
        int userNumber = 20080808;
        String holdDay = "20";
        String expected = "\"借书成功\"";
        AppointmentRequest form = new AppointmentRequest();
        form.setBookId(bookId);
        form.setUserNumber(userNumber);
        form.setHoldDay(holdDay);
        
        // Act
        String result = appointmengtController.appoint(bookId, userNumber, holdDay);
        
        // Assert
        assertEquals(expected, result);
    }
    
    @Test
    @DisplayName("appoint should return failure message if appointment is unsuccessful")
    void testAppointUnsuccessful() {
        // Arrange
        int bookId = 103;
        int userNumber = 20080808;
        String holdDay = "20";
        String expected = "\"借书失败\"";
        AppointmentRequest form = new AppointmentRequest();
        form.setBookId(bookId);
        form.setUserNumber(userNumber);
        form.setHoldDay(holdDay);
        
        // Act
        String result = appointmengtController.appoint(bookId, userNumber, holdDay);
        
        // Assert
        assertEquals(expected, result);
    }
    
    @Test
    @DisplayName("appoint should return failure message if bookId is negative")
    void testAppointWithNegativeBookId() {
        // Arrange
        int bookId = -1;
        int userNumber = 20080808;
        String holdDay = "20";
        String expected = "\"借书失败\"";
        AppointmentRequest form = new AppointmentRequest();
        form.setBookId(bookId);
        form.setUserNumber(userNumber);
        form.setHoldDay(holdDay);
        
        // Act
        String result = appointmengtController.appoint(bookId, userNumber, holdDay);
        
        // Assert
        assertEquals(expected, result);
    }
    
    @Test
    @DisplayName("appoint should return failure message if userNumber is zero")
    void testAppointWithZeroUserNumber() {
        // Arrange
        int bookId = 103;
        int userNumber = 0;
        String holdDay = "20";
        String expected = "\"借书失败\"";
        AppointmentRequest form = new AppointmentRequest();
        form.setBookId(bookId);
        form.setUserNumber(userNumber);
        form.setHoldDay(holdDay);
        
        // Act
        String result = appointmengtController.appoint(bookId, userNumber, holdDay);
        
        // Assert
        assertEquals(expected, result);
    }
    
    @Test
    @DisplayName("appoint should return failure message if holdDay is null")
    void testAppointWithNullHoldDay() {
        // Arrange
        int bookId = 103;
        int userNumber = 20080808;
        String holdDay = null;
        String expected = "\"借书失败\"";
        AppointmentRequest form = new AppointmentRequest();
        form.setBookId(bookId);
        form.setUserNumber(userNumber);
        form.setHoldDay(holdDay);
        
        // Act
        String result = appointmengtController.appoint(bookId, userNumber, holdDay);
        
        // Assert
        assertEquals(expected, result);
    }
}
