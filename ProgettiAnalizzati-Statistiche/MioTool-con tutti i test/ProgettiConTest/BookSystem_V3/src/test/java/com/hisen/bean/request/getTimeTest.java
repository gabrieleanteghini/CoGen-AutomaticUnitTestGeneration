package com.hisen.bean.request;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getTimeTest {

  private CommonRequest commonRequest;

  @Before
  public void setUp() {
    commonRequest = new CommonRequest();
  }

  @Test
  public void testGetTime() {
    assertNotNull(commonRequest.getTime());
  }

}
