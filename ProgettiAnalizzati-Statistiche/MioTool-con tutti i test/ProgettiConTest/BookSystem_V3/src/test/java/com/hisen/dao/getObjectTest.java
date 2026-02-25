package com.hisen.dao;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getObjectTest {

  @Test
  public void testGetObject() {
    RedisCache redisCache = new RedisCache("test");

    // Test when key does not exist
    Object result = redisCache.getObject("nonExistentKey");
    assertNull(result);

    // Test when key exists
    Object key = "testKey";
    Object value = "testValue";
    redisCache.putObject(key, value);
    result = redisCache.getObject(key);
    assertEquals(value, result);
  }

  @Test
  public void testGetObjectWhenKeyIsNull() {
    RedisCache redisCache = new RedisCache("test");

    Object result = redisCache.getObject(null);
    assertNull(result);
  }

  @Test
  public void testGetObjectWhenConnectionFails() {
    RedisCache redisCache = new RedisCache("test");

    RedisConnectionMock.failConnection();

    Object key = "testKey";
    Object value = "testValue";
    redisCache.putObject(key, value);

    Object result = redisCache.getObject(key);
    assertNull(result);

    RedisConnectionMock.reset();
  }

  @Test
  public void testGetObjectWhenSerializationFails() {
    RedisCache redisCache = new RedisCache("test");

    RedisSerializerMock.failSerialization();

    Object key = "testKey";
    Object value = "testValue";
    redisCache.putObject(key, value);

    Object result = redisCache.getObject(key);
    assertNull(result);

    RedisSerializerMock.reset();
  }

  @Test
  public void testGetObjectWhenConnectionIsNull() {
    RedisCache redisCache = new RedisCache("test");

    RedisCache.setJedisConnectionFactory(null);

    Object key = "testKey";
    Object value = "testValue";
    redisCache.putObject(key, value);

    Object result = redisCache.getObject(key);
    assertNull(result);
  }
}

public class getObjectTest {

  private static boolean shouldFailConnection = false;

  public static void failConnection() {
    shouldFailConnection = true;
  }

  public static JedisConnection getConnection() throws JedisConnectionException {
    if (shouldFailConnection) {
      throw new JedisConnectionException("Connection failed");
    }
    return null;
  }

  public static void reset() {
    shouldFailConnection = false;
  }
}

public class getObjectTest {

  private static boolean shouldFailSerialization = false;

  public static void failSerialization() {
    shouldFailSerialization = true;
  }

  public static RedisSerializer<Object> getSerializer() {
    if (shouldFailSerialization) {
      return null;
    }
    return null;
  }

  public static void reset() {
    shouldFailSerialization = false;
  }
}
