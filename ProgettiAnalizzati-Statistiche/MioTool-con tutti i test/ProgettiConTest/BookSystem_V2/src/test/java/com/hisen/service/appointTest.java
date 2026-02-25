package com.hisen.service;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import com.hisen.dao.form.AppointmentForm;
import com.hisen.entity.Appointment;

public class appointTest {
  
  private AppointmentService appointmentService;
  
  @Before
  void setUp() {
    appointmentService = new AppointmentServiceImpl(); // Replace with your implementation class name
  }
  
  @Test
  void testAppoint() {
    AppointmentForm record = new AppointmentForm();
    // Set up record object with required values for testing
    
    int result = appointmentService.appoint(record);
    
    // Assert the expected result
    assertEquals(0, result);
  }
  
}
