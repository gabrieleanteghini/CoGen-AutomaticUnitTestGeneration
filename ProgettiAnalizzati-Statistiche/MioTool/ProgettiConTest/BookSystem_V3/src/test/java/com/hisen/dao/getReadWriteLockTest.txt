package com.hisen.dao;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.concurrent.locks.ReadWriteLock;

public class getReadWriteLockTest {
  
  private RedisCache redisCache;
  
  @Before
  void setUp() {
    redisCache = new RedisCache("testId");
  }
  
  @Test
  void testGetReadWriteLock() {
    ReadWriteLock readWriteLock = redisCache.getReadWriteLock();
    
    assertNotNull(readWriteLock);
  }
  
  @Test
  void testGetReadWriteLockNotNull() {
    ReadWriteLock readWriteLock = redisCache.getReadWriteLock();
    
    assertNotNull(readWriteLock);
  }
  
  @Test
  void testGetReadWriteLockSameInstance() {
    ReadWriteLock readWriteLock1 = redisCache.getReadWriteLock();
    ReadWriteLock readWriteLock2 = redisCache.getReadWriteLock();
    
    assertSame(readWriteLock1, readWriteLock2);
  }

}
