package com.hisen.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

public class registerTest {
  
  @Test
  void testRegister() {
    // Existing test cases
  }
  
  @Test
  void testRegister() {
    // Test case 1: Valid registration
    HttpServletRequest request1 = new MockHttpServletRequest();
    HttpServletResponse response1 = new MockHttpServletResponse();
    String name1 = "John";
    String result1 = userInfoController.register(request1, response1, name1);
    assertEquals("成功", result1);
    
    // Test case 2: Invalid registration
    HttpServletRequest request2 = new MockHttpServletRequest();
    HttpServletResponse response2 = new MockHttpServletResponse();
    String name2 = "";
    String result2 = userInfoController.register(request2, response2, name2);
    assertEquals("失败", result2);
  }
  
}
