package com.hisen.dao;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getSizeTest {
  
  private RedisCache redisCache;
  
  @Before
  public void setUp() {
    String cacheId = "testCache";
    redisCache = new RedisCache(cacheId);
  }
  
  @Test
  public void testGetSize() {
    int expectedSize = 0;
    int actualSize = redisCache.getSize();
    
    assertEquals(expectedSize, actualSize);
  }
  
  @Test
  public void testGetSizeWithObjectsAdded() {
    // Set up the cache with some objects
    redisCache.putObject("key1", "value1");
    redisCache.putObject("key2", "value2");
    
    // Verify the size is correct
    int expectedSize = 2;
    int actualSize = redisCache.getSize();
    
    assertEquals(expectedSize, actualSize);
  }

  @Test
  public void testGetSizeAfterObjectRemoved() {
    // Set up the cache with some objects
    redisCache.putObject("key1", "value1");
    redisCache.putObject("key2", "value2");
    
    // Remove an object
    redisCache.removeObject("key1");
    
    // Verify the size is correct
    int expectedSize = 1;
    int actualSize = redisCache.getSize();
    
    assertEquals(expectedSize, actualSize);
  }

  @Test
  public void testGetSizeAfterClear() {
    // Set up the cache with some objects
    redisCache.putObject("key1", "value1");
    redisCache.putObject("key2", "value2");
    
    // Clear the cache
    redisCache.clear();
    
    // Verify the size is 0
    int expectedSize = 0;
    int actualSize = redisCache.getSize();
    
    assertEquals(expectedSize, actualSize);
  }

  @Test
  public void testGetSizeWithoutConnection() {
    // Set up the cache with some objects
    redisCache.putObject("key1", "value1");
    redisCache.putObject("key2", "value2");
    
    // Set the connection factory to null
    RedisCache.setJedisConnectionFactory(null);
    
    // Verify the size is still correct
    int expectedSize = 2;
    int actualSize = redisCache.getSize();
    
    assertEquals(expectedSize, actualSize);
  }
}
