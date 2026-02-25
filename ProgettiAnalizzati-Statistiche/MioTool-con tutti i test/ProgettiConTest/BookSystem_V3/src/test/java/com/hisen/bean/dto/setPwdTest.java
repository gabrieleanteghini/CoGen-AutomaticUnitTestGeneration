package com.hisen.bean.dto;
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

public class setPwdTest {

  private UserInfoLoginDto userInfo;

  @Before
  public void setUp() {
    userInfo = new UserInfoLoginDto();
  }

  @Test
  public void testSetPwd() {
    // Test null input
    userInfo.setPwd(null);
    assertNull(userInfo.getPwd());

    // Test empty string input
    userInfo.setPwd("");
    assertEquals("", userInfo.getPwd());

    // Test non-empty string input
    String password = "test123";
    userInfo.setPwd(password);
    assertEquals(password, userInfo.getPwd());
  }
}
