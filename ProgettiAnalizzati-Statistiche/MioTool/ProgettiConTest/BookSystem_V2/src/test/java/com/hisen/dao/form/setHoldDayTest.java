package com.hisen.dao.form;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class setHoldDayTest {

  private AppointmentForm appointmentForm;

  @Before
  public void setUp() {
    appointmentForm = new AppointmentForm();
  }

  @Test
  public void testSetHoldDay() {
    String holdDay = "2021-09-01";
    appointmentForm.setHoldDay(holdDay);
    assertEquals(holdDay, appointmentForm.getHoldDay());
  }

  @Test
  public void testSetHoldDay_Null() {
    appointmentForm.setHoldDay(null);
    assertNull(appointmentForm.getHoldDay());
  }

  @Test
  public void testSetHoldDay_EmptyString() {
    String holdDay = "";
    appointmentForm.setHoldDay(holdDay);
    assertEquals(holdDay, appointmentForm.getHoldDay());
  }

  @Test
  public void testSetHoldDay_WhitespaceString() {
    String holdDay = "   ";
    appointmentForm.setHoldDay(holdDay);
    assertEquals(holdDay, appointmentForm.getHoldDay());
  }
}
