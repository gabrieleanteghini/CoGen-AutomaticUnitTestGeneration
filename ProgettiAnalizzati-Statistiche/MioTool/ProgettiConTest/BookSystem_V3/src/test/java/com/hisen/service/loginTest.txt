package com.hisen.service;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class loginTest {
  
  private UserInfoService userInfoService;
  
  @Before
  public void setUp() {
    userInfoService = new UserInfoServiceImpl();
  }
  
  @Test
  public void testLogin() {
    // Test case 1: Valid login request
    UserLoginRequest validRequest = new UserLoginRequest("username", "password");
    UserLoginResponse response = userInfoService.login(validRequest);
    assertNotNull(response);
    assertEquals("success", response.getStatus());
    assertEquals("User login successful", response.getMessage());
    
    // Test case 2: Invalid login request, empty username
    UserLoginRequest invalidRequest = new UserLoginRequest("", "password");
    UserLoginResponse response2 = userInfoService.login(invalidRequest);
    assertNotNull(response2);
    assertEquals("error", response2.getStatus());
    assertEquals("Username cannot be empty", response2.getMessage());
    
    // Test case 3: Invalid login request, empty password
    UserLoginRequest invalidRequest2 = new UserLoginRequest("username", "");
    UserLoginResponse response3 = userInfoService.login(invalidRequest2);
    assertNotNull(response3);
    assertEquals("error", response3.getStatus());
    assertEquals("Password cannot be empty", response3.getMessage());
    
    // Test case 4: Invalid login request, both username and password empty
    UserLoginRequest invalidRequest3 = new UserLoginRequest("", "");
    UserLoginResponse response4 = userInfoService.login(invalidRequest3);
    assertNotNull(response4);
    assertEquals("error", response4.getStatus());
    assertEquals("Username cannot be empty", response4.getMessage());
    
    // Test case 5: Invalid login request, incorrect username and password
    UserLoginRequest invalidRequest4 = new UserLoginRequest("wrongusername", "wrongpassword");
    UserLoginResponse response5 = userInfoService.login(invalidRequest4);
    assertNotNull(response5);
    assertEquals("error", response5.getStatus());
    assertEquals("Invalid username or password", response5.getMessage());
  }
}
