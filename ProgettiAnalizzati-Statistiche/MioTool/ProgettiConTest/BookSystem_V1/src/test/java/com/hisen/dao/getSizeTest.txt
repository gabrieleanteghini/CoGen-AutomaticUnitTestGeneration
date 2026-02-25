package com.hisen.dao;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class getSizeTest {

  private RedisCache redisCache;

  @Before
  public void setUp() {
    redisCache = new RedisCache("testCache");
  }

  @Test
  public void testGetSize() {
    redisCache.putObject("key1", "value1");
    redisCache.putObject("key2", "value2");
    redisCache.putObject("key3", "value3");

    int size = redisCache.getSize();

    assertEquals(3, size);
  }

  @Test
  public void testGetSizeEmptyCache() {
    redisCache.clear();

    int size = redisCache.getSize();

    assertEquals(0, size);
  }

  @Test
  public void testGetSizeAfterPutObject() {
    redisCache.clear();

    redisCache.putObject("key1", "value1");

    int size = redisCache.getSize();

    assertEquals(1, size);
  }

  @Test
  public void testGetSizeAfterRemoveObject() {
    redisCache.clear();

    redisCache.putObject("key1", "value1");
    redisCache.putObject("key2", "value2");

    redisCache.removeObject("key1");

    int size = redisCache.getSize();

    assertEquals(1, size);
  }

  @AfterEach
  public void tearDown() {
    redisCache.clear();
  }

}
