package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserNumberEqualToTest {
  
  private AppointmentExample appointmentExample;
  private Criteria expectedCriteria;
  
  @Before
  public void setUp() {
    appointmentExample = new AppointmentExample();
    expectedCriteria = /* Set the expected criteria object */;
  }
  
  @Test
  public void testAndUserNumberEqualTo() {
    Criteria result = appointmentExample.andUserNumberEqualTo(5);
    assertEquals(expectedCriteria, result);
    /* Additional assertions or verifications */
  }
  
}
