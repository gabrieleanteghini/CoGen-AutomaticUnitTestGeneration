package com.hisen.bean.response;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getUserTypeTest {
  
  @Test
  public void testGetUserType() {
    UserLoginResponse response = new UserLoginResponse();
    Integer userType = 10;
    response.setUserType(userType);
    
    Integer result = response.getUserType();
    assertEquals(userType, result);
  }
  
}
