package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Date;

import org.junit.jupiter.api.Test;

public class andAppointmentTimeNotBetweenTest {
  
  @Test
  public void testAndAppointmentTimeNotBetween() {
    AppointmentExample.Criteria criteria = new AppointmentExample().andAppointmentTimeNotBetween(new Date(), new Date());
    
    // Assert statements here
    // ...
    // ...
  }
}
