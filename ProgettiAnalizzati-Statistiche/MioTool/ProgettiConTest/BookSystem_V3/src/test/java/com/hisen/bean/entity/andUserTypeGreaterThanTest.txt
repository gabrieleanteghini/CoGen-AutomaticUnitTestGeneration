package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class andUserTypeGreaterThanTest {
  
  @Test
  public void testAndUserTypeGreaterThan() {
    UserInfoExample example = new UserInfoExample();
    Criteria criteria = example.andUserTypeGreaterThan(5);
    
    assertNotNull(criteria);
    // Add additional assertions here if necessary
  }
}
