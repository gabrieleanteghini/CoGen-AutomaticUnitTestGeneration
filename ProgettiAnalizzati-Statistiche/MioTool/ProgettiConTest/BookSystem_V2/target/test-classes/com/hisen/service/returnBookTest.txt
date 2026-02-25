package com.hisen.service;

import com.hisen.dao.form.AppointmentForm;
import com.hisen.entity.Appointment;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class returnBookTest {

    private AppointmentService appointmentService = new AppointmentServiceImpl();

    @Test
    void returnBook_shouldReturnZero_whenRecordIsNull() {
        Appointment record = null;
        int result = appointmentService.returnBook(record);
        assertEquals(0, result);
    }

    @Test
    void returnBook_shouldReturnOne_whenRecordIsValid() {
        Appointment record = new Appointment();
        int result = appointmentService.returnBook(record);
        assertEquals(1, result);
    }

    @Test
    void returnBook_shouldReturnNegativeOne_whenRecordIsOverdue() {
        Appointment record = new Appointment();
        record.setDueDate("2021-01-01");
        int result = appointmentService.returnBook(record);
        assertEquals(-1, result);
    }

    @Test
    void returnBook_shouldReturnTwo_whenRecordIsReturnedOnTime() {
        Appointment record = new Appointment();
        record.setDueDate("2022-12-31");
        int result = appointmentService.returnBook(record);
        assertEquals(2, result);
    }
}
