package com.hisen.dao;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class removeObjectTest {

  @Test
  public void testRemoveObject() {
    RedisCache redisCache = new RedisCache("testCache");
    Object key = "key1";
    Object value = "value1";
    redisCache.putObject(key, value);
    Object result = redisCache.removeObject(key);
    assertNull(result);
  }

  @Test
  public void testRemoveObjectWithNullKey() {
    RedisCache redisCache = new RedisCache("testCache");
    Object key = null;
    Object result = redisCache.removeObject(key);
    assertNull(result);
  }

  @Test
  public void testRemoveObjectWithNonExistingKey() {
    RedisCache redisCache = new RedisCache("testCache");
    Object key = "nonExistingKey";
    Object result = redisCache.removeObject(key);
    assertNull(result);
  }

  @Test
  public void testRemoveObjectWithExpiredKey() {
    RedisCache redisCache = new RedisCache("testCache");
    Object key = "expiredKey";
    Object value = "value1";
    redisCache.putObject(key, value);
    try {
      Thread.sleep(3000);
    } catch (InterruptedException e) {
      e.printStackTrace();
    }
    Object result = redisCache.removeObject(key);
    assertNull(result);
  }

  @Test
  public void testRemoveObjectWithValidKey() {
    RedisCache redisCache = new RedisCache("testCache");
    Object key = "validKey";
    Object value = "value1";
    redisCache.putObject(key, value);
    Object result = redisCache.removeObject(key);
    assertEquals(value, result);
  }
}
