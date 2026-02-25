package com.hisen.bean.response;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getUserStateTest {

  private UserLoginResponse userLoginResponse;

  @Before
  public void setUp() {
    userLoginResponse = new UserLoginResponse();
  }

  @Test
  public void testGetUserState() {
    // Initialize the expected value
    Integer expectedUserState = 1;

    // Set the UserState using the setUserState method
    userLoginResponse.setUserState(expectedUserState);

    // Get the UserState using the getUserState method
    Integer actualUserState = userLoginResponse.getUserState();

    // Verify that the actual UserState is equal to the expected UserState
    assertEquals(expectedUserState, actualUserState);
  }

}
