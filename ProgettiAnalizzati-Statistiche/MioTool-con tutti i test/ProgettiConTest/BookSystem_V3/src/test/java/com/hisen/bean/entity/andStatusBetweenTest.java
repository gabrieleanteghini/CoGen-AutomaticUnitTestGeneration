package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andStatusBetweenTest {
  
  @Test
  public void testAndStatusBetween() {
    AppointmentExample example = new AppointmentExample();
    Criteria criteria = example.andStatusBetween(10, 20);
    assertEquals(criteria, example);
    
    // Add additional assertions or test cases if needed
    //...
  }
  
  // Add additional test methods for other methods in the class if needed
  //...
}
