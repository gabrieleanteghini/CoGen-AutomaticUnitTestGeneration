package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserAddressNotLikeTest {
  
  private UserExample userExample;
  
  @Before
  public void setUp() {
    userExample = new UserExample();
  }
  
  @Test
  public void testAndUserAddressNotLike() {
    Criteria result = userExample.andUserAddressNotLike("value");
    
    assertNotNull(result);
    assertEquals("user_address not like", result.getCriterion());
    assertEquals("value", result.getValue());
    assertEquals("userAddress", result.getProperty());
  }
}
