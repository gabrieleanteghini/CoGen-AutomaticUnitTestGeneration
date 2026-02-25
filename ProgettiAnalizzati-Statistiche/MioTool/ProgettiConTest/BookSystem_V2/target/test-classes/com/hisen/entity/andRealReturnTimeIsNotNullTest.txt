package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andRealReturnTimeIsNotNullTest {
  private AppointmentExample example;
  
  @Before
  public void setUp() {
    example = new AppointmentExample();
  }
  
  @Test
  public void testAndRealReturnTimeIsNotNull() {
    Criteria result = example.andRealReturnTimeIsNotNull();
    assertEquals(example, result);
    assertNotNull(result.getCriteria());
    assertEquals(1, result.getCriteria().size());
    assertEquals("real_return_time is not null", result.getCriteria().get(0));
  }
}
