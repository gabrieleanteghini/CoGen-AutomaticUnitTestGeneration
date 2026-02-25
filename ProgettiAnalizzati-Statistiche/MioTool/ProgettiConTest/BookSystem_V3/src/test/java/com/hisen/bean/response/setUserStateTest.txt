package com.hisen.bean.response;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setUserStateTest {
  
  private UserLoginResponse userLoginResponse;
  
  @Before
  public void setup() {
    userLoginResponse = new UserLoginResponse();
  }
  
  @Test
  public void testSetUserState() {
    Integer userState = 1;
    userLoginResponse.setUserState(userState);
    assertEquals(userState, userLoginResponse.getUserState());
  }
}
