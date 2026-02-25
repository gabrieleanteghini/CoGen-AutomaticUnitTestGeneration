package com.hisen.bean.entity;

import org.junit.jupiter.api.*;
import java.util.*;

public class andCreateTimeNotInTest {

  @Test
  public void testAndCreateTimeNotIn() {
    UserInfoExample example = new UserInfoExample();
    List<Date> values = new ArrayList<>();
    values.add(new Date());
    values.add(new Date());

    Criteria result = example.andCreateTimeNotIn(values);

    assertNotNull(result);
  }

  @Test
  public void testAndCreateTimeNotIn_WithEmptyList() {
    UserInfoExample example = new UserInfoExample();
    List<Date> values = new ArrayList<>();

    Criteria result = example.andCreateTimeNotIn(values);

    assertNotNull(result);
  }

  @Test
  public void testAndCreateTimeNotIn_WithNullList() {
    UserInfoExample example = new UserInfoExample();
    List<Date> values = null;

    Criteria result = example.andCreateTimeNotIn(values);

    assertNotNull(result);
  }

  @Test
  public void testAndCreateTimeNotIn_WithDistinctValues() {
    UserInfoExample example = new UserInfoExample();
    List<Date> values = new ArrayList<>();
    values.add(new Date(1617782400000L));
    values.add(new Date(1617868800000L));

    Criteria result = example.andCreateTimeNotIn(values);

    assertNotNull(result);
  }

}
