package com.hisen.dao;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class putObjectTest {

  private RedisCache redisCache;

  @Before
  public void setUp() {
    redisCache = new RedisCache("testCache");
  }

  @Test
  public void testPutObject() {
    Object key = "testKey";
    Object value = "testValue";

    redisCache.putObject(key, value);

    Object retrievedValue = redisCache.getObject(key);

    assertEquals(value, retrievedValue);
  }

  @Test
  public void testPutObject_NullKey() {
    Object value = "testValue";

    redisCache.putObject(null, value);

    assertNull(redisCache.getObject(null));
  }

  @Test
  public void testPutObject_NullValue() {
    Object key = "testKey";

    redisCache.putObject(key, null);

    assertNull(redisCache.getObject(key));
  }

  @Test
  public void testPutObject_EmptyKeyAndValue() {
    Object key = "";
    Object value = "";

    redisCache.putObject(key, value);

    assertEquals("", redisCache.getObject(key));
  }

  @Test
  public void testPutObject_DifferentKeys() {
    Object key1 = "testKey1";
    Object key2 = "testKey2";
    Object value1 = "testValue1";
    Object value2 = "testValue2";

    redisCache.putObject(key1, value1);
    redisCache.putObject(key2, value2);

    assertEquals(value1, redisCache.getObject(key1));
    assertEquals(value2, redisCache.getObject(key2));
  }
}
