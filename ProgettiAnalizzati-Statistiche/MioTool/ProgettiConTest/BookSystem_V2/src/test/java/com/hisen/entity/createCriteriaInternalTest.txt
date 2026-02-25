package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;
import com.hisen.entity.UserExample.Criteria;

public class createCriteriaInternalTest {
  
  @Test
  public void testCreateCriteriaInternal() {
    AppointmentExample appointmentExample = new AppointmentExample();
    Criteria criteria = appointmentExample.createCriteriaInternal();
    assertNotNull(criteria);
  }
  
  @Test
  public void testCreateCriteriaInternalNotNull() {
    AppointmentExample appointmentExample = new AppointmentExample();
    Criteria criteria = appointmentExample.createCriteriaInternal();
    assertNotNull(criteria);
  }
  
  @Test
  public void testCreateCriteriaInternalNotNull() {
    AppointmentExample appointmentExample = new AppointmentExample();
    Criteria criteria = appointmentExample.createCriteriaInternal();
    assertNotNull(criteria);
  }
}
