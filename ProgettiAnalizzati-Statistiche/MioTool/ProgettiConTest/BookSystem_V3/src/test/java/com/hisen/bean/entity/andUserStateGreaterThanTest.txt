package com.hisen.bean.entity;

// Import necessary classes
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserStateGreaterThanTest {
  
  @Test
  public void testAndUserStateGreaterThan() {
    // Create an instance of UserInfoExample
    UserInfoExample example = new UserInfoExample();
    
    // Call the method andUserStateGreaterThan() with a specific value
    Criteria criteria = example.andUserStateGreaterThan(5);
    
    // Verify the result
    assertNotNull(criteria);
    assertEquals("user_state >", criteria.getCriterion());
    assertEquals(Integer.valueOf(5), criteria.getValue());
    assertEquals("userState", criteria.getProperty());
  }
}
