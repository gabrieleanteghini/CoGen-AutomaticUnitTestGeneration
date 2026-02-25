package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserStateIsNullTest {
  
  private UserInfoExample example;

  @Before
  public void setup() {
    example = new UserInfoExample();
  }

  @Test
  public void testAndUserStateIsNull() {
    Criteria criteria = example.andUserStateIsNull();
    assertNotNull(criteria);
    
    // Add your assertions here
    // ...
  }
}
