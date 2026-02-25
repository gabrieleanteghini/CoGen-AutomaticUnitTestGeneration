package com.hisen.dao;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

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
    Object cachedValue = redisCache.getObject(key);
    assertEquals(value, cachedValue);
  }

  @Test
  public void testPutNullKey() {
    Object key = null;
    Object value = "testValue";
    assertThrows(IllegalArgumentException.class, () -> {
      redisCache.putObject(key, value);
    });
  }

  @Test
  public void testPutNullValue() {
    Object key = "testKey";
    Object value = null;
    redisCache.putObject(key, value);
    Object cachedValue = redisCache.getObject(key);
    assertNull(cachedValue);
  }

  @Test
  public void testPutExistingKey() {
    Object key = "testKey";
    Object originalValue = "originalValue";
    Object updatedValue = "updatedValue";
    redisCache.putObject(key, originalValue);
    redisCache.putObject(key, updatedValue);
    Object cachedValue = redisCache.getObject(key);
    assertEquals(updatedValue, cachedValue);
  }

  @Test
  public void testPutMultipleObjects() {
    Object key1 = "testKey1";
    Object value1 = "testValue1";
    Object key2 = "testKey2";
    Object value2 = "testValue2";
    redisCache.putObject(key1, value1);
    redisCache.putObject(key2, value2);
    Object cachedValue1 = redisCache.getObject(key1);
    Object cachedValue2 = redisCache.getObject(key2);
    assertEquals(value1, cachedValue1);
    assertEquals(value2, cachedValue2);
  }

  @Test
  public void testPutObjectWithExpiredTime() {
    Object key = "testKey";
    Object value = "testValue";
    redisCache.putObject(key, value, 10);
    try {
      Thread.sleep(11000);
    } catch (InterruptedException e) {
      e.printStackTrace();
    }
    Object cachedValue = redisCache.getObject(key);
    assertNull(cachedValue);
  }

  @Test
  public void testPutObjectWithInvalidValue() {
    Object key = "testKey";
    Object value = new InvalidObject();
    assertThrows(RuntimeException.class, () -> {
      redisCache.putObject(key, value);
    });
  }

  @AfterEach
  public void tearDown() {
    redisCache.clear();
  }
}
