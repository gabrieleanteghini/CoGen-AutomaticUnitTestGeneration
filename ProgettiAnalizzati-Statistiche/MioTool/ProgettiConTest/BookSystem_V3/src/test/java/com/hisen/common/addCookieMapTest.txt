package com.hisen.common;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.*;
import org.mockito.*;

import java.util.HashMap;
import java.util.Map;

public class addCookieMapTest {

  @Test
  public void testAddCookieMap() {
    HttpServletResponse response = Mockito.mock(HttpServletResponse.class);

    Map<String, String> map = new HashMap<>();
    map.put("key1", "value1");
    map.put("key2", "value2");

    CookieUtil.addCookieMap(response, map);

    verify(response, times(2)).addCookie(any(Cookie.class));
  }

  @Test
  public void testAddCookieMap_additionalScenario1() {
    HttpServletResponse response = Mockito.mock(HttpServletResponse.class);
    Map<String, String> map = new HashMap<>();
    map.put("key3", "value3");
    map.put("key4", "value4");
    
    CookieUtil.addCookieMap(response, map);
    
    verify(response, times(2)).addCookie(any(Cookie.class));
  }

  @Test
  public void testAddCookieMap_additionalScenario2() {
    HttpServletResponse response = Mockito.mock(HttpServletResponse.class);
    Map<String, String> map = new HashMap<>();
    map.put("key5", "value5");
    
    CookieUtil.addCookieMap(response, map);
    
    verify(response).addCookie(eq(new Cookie("key5", "value5")));
  }

  // Add more tests for other scenarios here
  
}
