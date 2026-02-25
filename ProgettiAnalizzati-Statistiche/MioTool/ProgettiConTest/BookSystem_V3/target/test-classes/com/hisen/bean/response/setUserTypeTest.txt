package com.hisen.bean.response;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setUserTypeTest {
  
  UserLoginResponse userLoginResponse;
  
  @Before
  void setUp() {
    userLoginResponse = new UserLoginResponse();
  }
  
  @Test
  void setUserType_SetValidUserType_UserTypeSetSuccessfully() {
    // Arrange
    Integer userType = 1;
    
    // Act
    userLoginResponse.setUserType(userType);
    
    // Assert
    assertEquals(userType, userLoginResponse.getUserType());
  }
  
  @Test
  void setUserType_SetNullUserType_ThrowsNullPointerException() {
    // Arrange
    Integer userType = null;
    
    // Act and Assert
    assertThrows(NullPointerException.class, () -> {
      userLoginResponse.setUserType(userType);
    });
  }
  
}
