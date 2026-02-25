package com.hisen.dao;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class RedisCacheTest {

  @Test
  public void testRedisCacheConstructorWithValidId() {
    RedisCache redisCache = new RedisCache("testId");
    assertNotNull(redisCache);
    assertEquals("testId", redisCache.getId());
  }

  @Test
  public void testRedisCacheConstructorWithNullId() {
    assertThrows(IllegalArgumentException.class, () -> new RedisCache(null));
  }

  @Test
  public void testRedisCacheConstructorWithEmptyId() {
    assertThrows(IllegalArgumentException.class, () -> new RedisCache(""));
  }

  @Test
  public void testRedisCacheConstructorWithWhitespaceId() {
    assertThrows(IllegalArgumentException.class, () -> new RedisCache("   "));
  }
  
}
