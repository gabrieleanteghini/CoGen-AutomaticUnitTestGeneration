package com.hisen.dao;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;

import org.aspectj.lang.annotation.After;
import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class clearTest {

  private RedisCache redisCache;

  @Before
  public void setUp() {
    redisCache = new RedisCache("testCache");
  }

  @After
  public void tearDown() {
    redisCache.clear();
  }

  @Test
  public void testClear() {
    redisCache.putObject("key1", "value1");
    redisCache.putObject("key2", "value2");
    redisCache.putObject("key3", "value3");
    redisCache.clear();
    assertNull(redisCache.getObject("key1"));
    assertNull(redisCache.getObject("key2"));
    assertNull(redisCache.getObject("key3"));
  }

  @Test
  public void testClearWithEmptyCache() {
    redisCache.clear();
    assertEquals(0, redisCache.getSize());
  }

  @Test
  public void testClearWithNonEmptyCache() {
    redisCache.putObject("key1", "value1");
    redisCache.putObject("key2", "value2");
    redisCache.clear();
    assertEquals(0, redisCache.getSize());
  }

  @Test
  public void testClearWithExpiredKeys() {
    redisCache.putObject("key1", "value1", 1);
    redisCache.putObject("key2", "value2", 1);
    redisCache.putObject("key3", "value3", 1);
    try {
      Thread.sleep(1500);
    } catch (InterruptedException e) {
      e.printStackTrace();
    }
    redisCache.clear();
    assertNull(redisCache.getObject("key1"));
    assertNull(redisCache.getObject("key2"));
    assertNull(redisCache.getObject("key3"));
  }
}
