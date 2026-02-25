package com.hisen.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import org.mockito.Mockito;

import javax.servlet.http.HttpServletRequest;

public class checkJWTTest {

  private UserInfoServiceImpl userService;
  private HttpServletRequest request;

  @Before
  public void setUp() {
    userService = new UserInfoServiceImpl();
    request = Mockito.mock(HttpServletRequest.class);
  }

  @Test
  public void testCheckJWT_WithValidJWT_ReturnsTrue() {
    Mockito.when(request.getHeader("Authorization")).thenReturn("valid-jwt");
    Mockito.when(request.getHeader("name")).thenReturn("valid-name");
    boolean result = userService.checkJWT(request);
    assertTrue(result);
  }

  @Test
  public void testCheckJWT_WithInvalidJWT_ReturnsFalse() {
    Mockito.when(request.getHeader("Authorization")).thenReturn("invalid-jwt");
    Mockito.when(request.getHeader("name")).thenReturn("invalid-name");
    boolean result = userService.checkJWT(request);
    assertFalse(result);
  }

  @Test
  public void testCheckJWT_WithEmptyHeaders_ReturnsFalse() {
    Mockito.when(request.getHeader("Authorization")).thenReturn(null);
    Mockito.when(request.getHeader("name")).thenReturn(null);
    boolean result = userService.checkJWT(request);
    assertFalse(result);
  }

  @Test
  public void testCheckJWT_WithMissingHeaders_ReturnsFalse() {
    Mockito.when(request.getHeader("Authorization")).thenReturn(null);
    Mockito.when(request.getHeader("name")).thenReturn(null);
    boolean result = userService.checkJWT(request);
    assertFalse(result);
  }

  @Test
  public void testCheckJWT_WithInvalidPassword_ReturnsFalse() {
    Mockito.when(request.getHeader("Authorization")).thenReturn("valid-jwt");
    Mockito.when(request.getHeader("name")).thenReturn("valid-name");
    Mockito.when(userService.getMapper().checkJWT(Mockito.anyString())).thenReturn("different-password");
    boolean result = userService.checkJWT(request);
    assertFalse(result);
  }

  @Test
  public void testCheckJWT_WithValidJWTAndValidPassword_ReturnsTrue() {
    Mockito.when(request.getHeader("Authorization")).thenReturn("valid-jwt");
    Mockito.when(request.getHeader("name")).thenReturn("valid-name");
    Mockito.when(userService.getMapper().checkJWT(Mockito.anyString())).thenReturn("valid-password");
    boolean result = userService.checkJWT(request);
    assertTrue(result);
  }
}
