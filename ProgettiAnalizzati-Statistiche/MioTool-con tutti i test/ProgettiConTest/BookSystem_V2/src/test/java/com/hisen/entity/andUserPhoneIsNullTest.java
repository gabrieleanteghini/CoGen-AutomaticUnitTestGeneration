package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import com.hisen.entity.UserExample;

public class andUserPhoneIsNullTest {
  
  @Test
  public void testAndUserPhoneIsNull() {
    UserExample.Criteria criteria = new UserExample.Criteria();
    criteria.andUserPhoneIsNull();
    // Add assertions here to verify the behavior of the method
  }
  
  // Add more tests for other methods if necessary
  
}
