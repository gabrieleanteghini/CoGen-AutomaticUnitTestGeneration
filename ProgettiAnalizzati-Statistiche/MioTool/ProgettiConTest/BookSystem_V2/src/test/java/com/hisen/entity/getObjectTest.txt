package com.hisen.dao;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

@ExtendWith(MockitoExtension.class)
public class getObjectTest {

  private RedisCache redisCache;

  @Mock
  private JedisConnectionFactory jedisConnectionFactory;

  @Before
  public void setup() {
    RedisCache.setJedisConnectionFactory(jedisConnectionFactory);
    redisCache = new RedisCache("test");
  }

  @Test
  public void testGetObjesct() {
    // Create a sample key-value pair
    String key = "myKey";
    String value = "myValue";
    RedisSerializer<Object> serializer = new JdkSerializationRedisSerializer();
    byte[] byteArray = serializer.serialize(value);
    JedisConnection jedisConnection = mock(JedisConnection.class);
    
    when(jedisConnectionFactory.getConnection()).thenReturn(jedisConnection);
    when(jedisConnection.get(serializer.serialize(key))).thenReturn(byteArray);

    // Retrieve the value using getObject method
    Object retrievedValue = redisCache.getObject(key);

    // Check if the retrieved value matches the original value
    assertEquals(value, retrievedValue);
  }

  @Test
  public void testGetObject_NullKey() {
    // Retrieve the value with null key using getObject method
    Object retrievedValue = redisCache.getObject(null);

    // Check if the retrieved value is null
    assertNull(retrievedValue);
  }

  @Test
  public void testGetObject_ConnectionException() {
    // Create a sample key
    String key = "myKey";
    RedisSerializer<Object> serializer = new JdkSerializationRedisSerializer();
    JedisConnection jedisConnection = mock(JedisConnection.class);
    
    when(jedisConnectionFactory.getConnection()).thenReturn(jedisConnection);
    when(jedisConnection.get(serializer.serialize(key))).thenThrow(JedisConnectionException.class);

    // Retrieve the value using getObject method
    Object retrievedValue = redisCache.getObject(key);

    // Check if the retrieved value is null
    assertNull(retrievedValue);
  }

  @AfterEach
  public void teardown() {
    redisCache.clear();
  }
  @Before
  public void setup() {
    redisCache = new RedisCache("test");
  }
  
  @Test
  public void testGetObject() {
    // Create a sample key-value pair
    Object key = "myKey";
    Object value = "myValue";
    redisCache.putObject(key, value);
    
    // Retrieve the value using getObject method
    Object retrievedValue = redisCache.getObject(key);
    
    // Check if the retrieved value matches the original value
    assertEquals(value, retrievedValue);
  }
  
  @AfterEach
  public void teardown() {
    redisCache.clear();
  }
}
