package com.hisen.dao;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class putObjectTest {

  private RedisCache redisCache;

  @Before
  public void setUp() {
    redisCache = new RedisCache("testCache");
    RedisCache.setJedisConnectionFactory(new JedisConnectionFactory());
  }

  @Test
  public void testPutObject() {
    Object key = "testKey";
    Object value = "testValue";

    redisCache.putObject(key, value);

    assertEquals(value, redisCache.getObject(key));
  }
  
  @Test
  public void testPutDuplicateKey() {
    Object key = "testKey";
    Object value1 = "testValue1";
    Object value2 = "testValue2";

    redisCache.putObject(key, value1);
    redisCache.putObject(key, value2);

    assertEquals(value2, redisCache.getObject(key));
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

    assertNull(redisCache.getObject(key));
  }

  @Test
  public void testPutAndGetLargeValue() {
    Object key = "testKey";
    StringBuilder sb = new StringBuilder();
    for (int i = 0; i < 1000000; i++) {
      sb.append("a");
    }
    Object value = sb.toString();

    redisCache.putObject(key, value);

    assertEquals(value, redisCache.getObject(key));
  }

  @AfterEach
  public void tearDown() {
    redisCache.clear();
  }
}
