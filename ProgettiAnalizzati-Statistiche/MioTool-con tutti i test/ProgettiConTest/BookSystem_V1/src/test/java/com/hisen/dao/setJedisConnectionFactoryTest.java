package com.hisen.dao;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;
import org.springframework.data.redis.connection.jedis.JedisConnectionFactory;

import com.alibaba.druid.mock.MockBlob;
import com.hisen.entity.Book;

public class setJedisConnectionFactoryTest {

  @Test
  public void testSetJedisConnectionFactory() {
    RedisCacheTransfer redisCacheTransfer = new RedisCacheTransfer();
    JedisConnectionFactory mockJedisConnectionFactory = MockBlob.mock(JedisConnectionFactory.class);

    redisCacheTransfer.setJedisConnectionFactory(mockJedisConnectionFactory);

    JedisConnectionFactory actualJedisConnectionFactory = RedisCache.getJedisConnectionFactory();
    assertEquals(mockJedisConnectionFactory, actualJedisConnectionFactory);
  }

  @Test
  public void testSetJedisConnectionFactory_NullInput() {
    RedisCacheTransfer redisCacheTransfer = new RedisCacheTransfer();

    redisCacheTransfer.setJedisConnectionFactory(null);

    JedisConnectionFactory actualJedisConnectionFactory = RedisCache.getJedisConnectionFactory();
    assertNull(actualJedisConnectionFactory);
  }
}
