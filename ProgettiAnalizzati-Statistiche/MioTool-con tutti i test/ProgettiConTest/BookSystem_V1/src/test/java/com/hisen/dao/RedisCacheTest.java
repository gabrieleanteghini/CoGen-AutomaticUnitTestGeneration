package com.hisen.dao;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class RedisCacheTest {
  
  @Test
  public void testConstructor() {
    final String id = "testId";
    RedisCache redisCache = new RedisCache(id);
    assertNotNull(redisCache);
    assertEquals(id, redisCache.getId());
  }

  @Test
  public void testConstructorWithNonNullId() {
    final String id = "testId";
    RedisCache redisCache = new RedisCache(id);
    assertNotNull(redisCache);
    assertEquals(id, redisCache.getId());
  }
}
