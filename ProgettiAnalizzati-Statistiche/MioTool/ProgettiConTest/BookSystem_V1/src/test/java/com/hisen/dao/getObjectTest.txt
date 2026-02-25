package com.hisen.dao;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class getObjectTest {

  private RedisCache redisCache;
  private Object key;

  @Before
  public void setUp() {
    redisCache = new RedisCache("test");
    key = "testKey";
  }

  @Test
  public void testGetObject() {
    redisCache.putObject(key, "testValue");
    Object result = redisCache.getObject(key);
    assertEquals("testValue", result);
  }

  @Test
  public void testGetObjectWithNonExistingKey() {
    Object result = redisCache.getObject("nonExistingKey");
    assertNull(result);
  }

  @Test
  public void testGetObjectAfterRemovingObject() {
    redisCache.putObject(key, "testValue");
    redisCache.removeObject(key);
    Object result = redisCache.getObject(key);
    assertNull(result);
  }

  @Test
  public void testGetObjectMultipleTimes() {
    redisCache.putObject(key, "testValue");
    for (int i = 0; i < 5; i++) {
      Object result = redisCache.getObject(key);
      assertEquals("testValue", result);
    }
  }
}
