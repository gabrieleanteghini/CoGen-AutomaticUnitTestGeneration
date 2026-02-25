package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class andUserNumberIsNullTest {
  
  @Test
  public void testAndUserNumberIsNull() {
    AppointmentExample appointmentExample = new AppointmentExample();
    Criteria criteria = appointmentExample.andUserNumberIsNull();
    assertNotNull(criteria);
    
    String expectedCriterion = "user_number is null";
    String actualCriterion = criteria.getSomeProperty();
    assertEquals(expectedCriterion, actualCriterion);
  }
  
}
