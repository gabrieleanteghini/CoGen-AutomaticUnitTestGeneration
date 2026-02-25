package com.hisen.bean.entity;

// Import necessary classes
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andRealReturnTimeEqualToTest {
  
  @Test
  public void testAndRealReturnTimeEqualTo() {
    // Prepare test data
    AppointmentExample.Criteria criteria = new AppointmentExample.Criteria();
    Date value = new Date(); // Replace with desired date value
    
    // Call tested method
    AppointmentExample.Criteria result = criteria.andRealReturnTimeEqualTo(value);
    
    // Verify the result
    // TODO: Add specific assertions for the result if necessary
        
    // Verify method chaining
    assertSame(criteria, result);
  }
}
