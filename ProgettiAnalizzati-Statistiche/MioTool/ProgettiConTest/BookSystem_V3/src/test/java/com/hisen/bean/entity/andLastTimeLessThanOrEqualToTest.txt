package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.Date;

public class andLastTimeLessThanOrEqualToTest {

  @Test
  public void testAndLastTimeLessThanOrEqualTo() {
    UserInfoExample instance = new UserInfoExample();
    Criteria criteria = instance.andLastTimeLessThanOrEqualTo(date);
    
    assertNotNull(criteria);
    assertEquals(instance, criteria);
  }

  @Test
  public void testAndLastTimeLessThanOrEqualToWithNullValue() {
    UserInfoExample instance = new UserInfoExample();
    Criteria criteria = instance.andLastTimeLessThanOrEqualTo(null);
    
    assertNotNull(criteria);
    assertEquals(instance, criteria);
  }

  @Test
  public void testAndLastTimeLessThanOrEqualToWithValue() {
    UserInfoExample instance = new UserInfoExample();
    Date date = new Date();
    Criteria criteria = instance.andLastTimeLessThanOrEqualTo(date);
    
    assertNotNull(criteria);
    assertEquals(instance, criteria);
    // Add your specific assertions for this scenario
  }
}
