package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andStatusGreaterThanTest {
  
  @Test
  public void testAndStatusGreaterThan() {
    // Given
    AppointmentExample example = new AppointmentExample();
    Integer value = 5;
    
    // When
    Criteria result = example.andStatusGreaterThan(value);
    
    // Then
    assertNotNull(result);
    // Add more assertions if necessary
  }
}
public class andStatusGreaterThanTest {
  // Your implementation of Criteria class
}
public class andStatusGreaterThanTest {
  // your other methods
  
  public Criteria andStatusGreaterThan(Integer value) {
    addCriterion("status >", value, "status");
    return (Criteria) this;
  }
  
  // your other methods
}
