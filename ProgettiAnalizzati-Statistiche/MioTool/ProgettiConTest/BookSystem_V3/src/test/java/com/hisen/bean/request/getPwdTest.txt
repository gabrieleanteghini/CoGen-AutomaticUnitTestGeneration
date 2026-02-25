package com.hisen.bean.request;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;


public class getPwdTest {
  
  @Test
  void testGetPwd() {
    UserLoginRequest request = new UserLoginRequest();
    
    // Test case 1: pwd is null
    assertNull(request.getPwd());
    
    // Test case 2: pwd is empty
    request.setPwd("");
    assertEquals("", request.getPwd());
    
    // Test case 3: pwd is not null and not empty
    request.setPwd("password123");
    assertEquals("password123", request.getPwd());
  }
  
}
