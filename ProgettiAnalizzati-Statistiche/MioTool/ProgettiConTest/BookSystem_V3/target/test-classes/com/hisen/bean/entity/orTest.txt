package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class orTest {
  
  @Test
  public void testOr() {
    UserInfoExample example = new UserInfoExample();
    Criteria criteria = example.or();
    
    assertNotNull(criteria);
    assertEquals(example.getOredCriteria().size(), 1);
    assertSame(criteria, example.getOredCriteria().get(0));
  }
  
}
