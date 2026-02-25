package com.hisen.dao;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;
public class getReadWriteLockTest {

  @Test
  void testGetReadWriteLock() {
    RedisCache redisCache = new RedisCache("testCache");
    assertNotNull(redisCache.getReadWriteLock());
  }
  
}
