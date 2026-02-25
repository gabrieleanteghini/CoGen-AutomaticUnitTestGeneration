package com.hisen.bean.response;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getNameTest {
  
  private UserLoginResponse userLoginResponse;
  
  @Before
  public void setUp() {
    userLoginResponse = new UserLoginResponse();
    userLoginResponse.setName("John Doe");
  }
  
  @Test
  public void testGetName() {
    String expectedName = "John Doe";
    String actualName = userLoginResponse.getName();
    assertEquals(expectedName, actualName);
  }
  
}
