package com.hisen.bean.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class getResMsgTest {
  
  @Test
  public void testGetResMsg() {
    CommonResponse commonResponse = new CommonResponse();
    commonResponse.setResMsg("Hello");
    assertEquals("Hello", commonResponse.getResMsg());
  }
}
