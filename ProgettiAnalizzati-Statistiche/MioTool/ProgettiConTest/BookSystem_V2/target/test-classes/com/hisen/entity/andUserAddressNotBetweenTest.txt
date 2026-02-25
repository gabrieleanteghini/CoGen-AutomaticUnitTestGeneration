package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserAddressNotBetweenTest {
  
  @Test
  public void testAndUserAddressNotBetween() {
    // Create an instance of UserExample and set any required dependencies
    UserExample userExample = new UserExample();
    
    // Provide test input values
    String value1 = "address1";
    String value2 = "address2";
    
    // Execute the method
    Criteria result = userExample.andUserAddressNotBetween(value1, value2);
    
    // Perform assertions to validate the output
    assertNotNull(result);
    assertEquals("user_address not between", result.getCriterion());
    assertEquals(value1, result.getValue1());
    assertEquals(value2, result.getValue2());
    assertEquals("userAddress", result.getProperty());
    assertSame(Criteria.class, result.getClass());
  }
  
}
