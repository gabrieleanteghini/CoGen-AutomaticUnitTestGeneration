package com.hisen.dao;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class clearTest {
  
  private RedisCache redisCache;
  
  @BeforeEach
  void setup() {
    redisCache = new RedisCache("testCache");
  }
  
  @Test
  void testClear() {
    redisCache.putObject("key1", "value1");
    redisCache.putObject("key2", "value2");
    redisCache.putObject("key3", "value3");
    
    redisCache.clear();
    
    assertNull(redisCache.getObject("key1"));
    assertNull(redisCache.getObject("key2"));
    assertNull(redisCache.getObject("key3"));
  }
  
  @Test
  void testClearWhenCacheIsEmpty() {
    redisCache.clear();
    
    assertNull(redisCache.getObject("key1"));
    assertNull(redisCache.getObject("key2"));
    assertNull(redisCache.getObject("key3"));
  }
  
  @Test
  void testClearWhenCacheContainsOtherData() {
    redisCache.putObject("keyA", "valueA");
    redisCache.putObject("keyB", "valueB");
    redisCache.putObject("keyC", "valueC");
    
    redisCache.clear();
    
    assertNull(redisCache.getObject("keyA"));
    assertNull(redisCache.getObject("keyB"));
    assertNull(redisCache.getObject("keyC"));
  }
  
  @Test
  void testClearWhenCacheContainsNullValues() {
    redisCache.putObject("keyX", null);
    redisCache.putObject("keyY", null);
    redisCache.putObject("keyZ", null);
    
    redisCache.clear();
    
    assertNull(redisCache.getObject("keyX"));
    assertNull(redisCache.getObject("keyY"));
    assertNull(redisCache.getObject("keyZ"));
  }
}
