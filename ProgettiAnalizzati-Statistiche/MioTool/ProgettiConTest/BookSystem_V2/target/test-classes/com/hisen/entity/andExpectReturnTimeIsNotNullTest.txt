package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andExpectReturnTimeIsNotNullTest {

  @Test
  public void testAndExpectReturnTimeIsNotNull() {
    AppointmentExample.Criteria criteria = new AppointmentExample.Criteria();
    AppointmentExample.Criteria result = criteria.andExpectReturnTimeIsNotNull();
    assertNotNull(result);
    assertSame(criteria, result);
    assertTrue(criteria.isExpectReturnTimeIsNotNull());
  }

}
