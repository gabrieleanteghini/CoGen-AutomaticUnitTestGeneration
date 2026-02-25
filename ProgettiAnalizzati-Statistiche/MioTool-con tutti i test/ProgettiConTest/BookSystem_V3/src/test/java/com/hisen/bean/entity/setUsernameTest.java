package com.hisen.bean.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import java.sql.Date;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import com.hisen.bean.entity.JWTInfo;
import com.hisen.bean.entity.AppointmentExample.Criteria;

public class setUsernameTest {
  
  private JWTInfo jwtInfo;
  
  @Before
  public void setUp() {
    jwtInfo = new JWTInfo();
  }
  
  @Test
  public void testSetUsername() {
    // Test when the username is null
    String username = null;
    jwtInfo.setUsername(username);
    assertNull(jwtInfo.getUsername());
    
    // Test when the username is an empty string
    username = "";
    jwtInfo.setUsername(username);
    assertEquals("", jwtInfo.getUsername());
    
    // Test when the username is a non-empty string
    username = "john_doe";
    jwtInfo.setUsername(username);
    assertEquals("john_doe", jwtInfo.getUsername());
  }
}
