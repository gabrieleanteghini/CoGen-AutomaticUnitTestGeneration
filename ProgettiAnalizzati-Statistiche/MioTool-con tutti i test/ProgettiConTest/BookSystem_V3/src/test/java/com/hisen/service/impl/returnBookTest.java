package com.hisen.service.impl;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Before;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.hisen.bean.entity.Appointment;
import com.hisen.dao.AppointmentMapper;

import java.util.Date;
import java.util.List;

public class returnBookTest {

  @Mock
  private AppointmentMapper appointmentMapper;

  @InjectMocks
  private AppointmentServiceImpl appointmentService;

  @Before
  public void setup() {
    MockitoAnnotations.initMocks(this);
  }

  @Test
  public void testReturnBookWhenAppointmentExistsAndStatusIsZero() {
    // Mock data
    Appointment appointment = new Appointment();
    appointment.setAppointmentId(1);
    appointment.setUserNumber(1001);
    appointment.setBookId(10001);
    appointment.setStatus(0);

    Mockito.when(appointmentMapper.selectByExample(Mockito.any())).thenReturn(List.of(appointment));

    // Method call
    int result = appointmentService.returnBook(appointment);

    // Assertions
    assertEquals(1, result);
    assertEquals(1, appointment.getStatus());
    assertNotNull(appointment.getRealReturnTime());
  }

  @Test
  public void testReturnBookWhenAppointmentExistsAndStatusIsNotZero() {
    // Mock data
    Appointment appointment = new Appointment();
    appointment.setAppointmentId(2);
    appointment.setUserNumber(1002);
    appointment.setBookId(10002);
    appointment.setStatus(1);

    Mockito.when(appointmentMapper.selectByExample(Mockito.any())).thenReturn(List.of(appointment));

    // Method call
    int result = appointmentService.returnBook(appointment);

    // Assertions
    assertEquals(0, result);
  }
  
  @Test
  public void testReturnBookWhenAppointmentExistsAndStatusIsNotZeroAndNoRealReturnTime() {
    // Mock data
    Appointment appointment = new Appointment();
    appointment.setAppointmentId(3);
    appointment.setUserNumber(1003);
    appointment.setBookId(10003);
    appointment.setStatus(1);

    Mockito.when(appointmentMapper.selectByExample(Mockito.any())).thenReturn(List.of(appointment));

    // Method call
    int result = appointmentService.returnBook(appointment);

    // Assertions
    assertEquals(0, result);
  }

  @Test
  public void testReturnBookWhenAppointmentExistsAndStatusIsNotZeroAndHasRealReturnTime() {
    // Mock data
    Appointment appointment = new Appointment();
    appointment.setAppointmentId(4);
    appointment.setUserNumber(1004);
    appointment.setBookId(10004);
    appointment.setStatus(1);
    appointment.setRealReturnTime(new Date());

    Mockito.when(appointmentMapper.selectByExample(Mockito.any())).thenReturn(List.of(appointment));

    // Method call
    int result = appointmentService.returnBook(appointment);

    // Assertions
    assertEquals(0, result);
  }

  @Test
  public void testReturnBookWhenNoAppointmentExists() {
    // Mock data
    Mockito.when(appointmentMapper.selectByExample(Mockito.any())).thenReturn(List.of());

    // Method call
    int result = appointmentService.returnBook(new Appointment());

    // Assertions
    assertEquals(0, result);
  }
}
