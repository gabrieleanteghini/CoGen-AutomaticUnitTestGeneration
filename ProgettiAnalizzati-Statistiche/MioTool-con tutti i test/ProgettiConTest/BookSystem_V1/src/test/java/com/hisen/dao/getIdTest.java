package com.hisen.dao;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class getIdTest {

  private RedisCache redisCache;

  @Before
  public void setup() {
    redisCache = new RedisCache("testCache");
  }

  @Test
  public void testGetIvd() {
    String id = redisCache.getId();
    assertEquals("testCache", id);
  }
  
  @Test
  public void testGetIdNotNull() {
    assertNotNull(redisCache.getId());
  }
  
  @Test
  public void testGetIdSameInstance() {
    RedisCache anotherCache = new RedisCache("testCache");
    assertSame(redisCache.getId(), anotherCache.getId());
  }
  
  @Test
  public void testGetIdNotSameInstance() {
    RedisCache anotherCache = new RedisCache("anotherCache");
    assertNotSame(redisCache.getId(), anotherCache.getId());
  }

  // Existing test
  @Test
  public void testGetId() {
    String id = redisCache.getId();
    assertEquals("testCache", id);
  }
}
