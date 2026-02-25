package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.dao.RedisCache;
import com.hisen.entity.Book;

public class getIdTest {

  private RedisCache redisCache;

  @Before
  public void setup() {
    redisCache = new RedisCache("testCache");
  }

  @Test
  public void getIdTest() {
    // given
    String expectedId = "testCache";

    // when
    String actualId = redisCache.getId();

    // then
    assertEquals(expectedId, actualId);
  }
}
