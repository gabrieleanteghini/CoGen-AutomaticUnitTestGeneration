package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserStateLessThanTest {
  
  // your code

  @Test
  public void testAndUserStateLessThan() {
    UserInfoExample example = new UserInfoExample();
    Criteria result = example.andUserStateLessThan(5);
    assertNotNull(result);
    
    // Add your assertions here
    // e.g., assertEquals(expectedValue, result.getXXX());
  }
}
