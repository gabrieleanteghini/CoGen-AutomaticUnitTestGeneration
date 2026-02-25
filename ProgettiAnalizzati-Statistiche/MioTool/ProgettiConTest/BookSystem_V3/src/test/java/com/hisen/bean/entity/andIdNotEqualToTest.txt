package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class andIdNotEqualToTest {

  @Test
  public void testAndIdNotEqualTo() {
    UserInfoExample.Criteria criteria = new UserInfoExample.Criteria();
    Integer value = 10;
    UserInfoExample.Criteria result = criteria.andIdNotEqualTo(value);
    assertSame(criteria, result);
    // Additional assertions if required
  }

}
