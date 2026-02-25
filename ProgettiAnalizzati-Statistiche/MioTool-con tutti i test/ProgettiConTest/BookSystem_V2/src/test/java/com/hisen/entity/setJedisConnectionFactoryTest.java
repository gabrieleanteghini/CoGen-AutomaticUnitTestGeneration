package com.hisen.dao;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setJedisConnectionFactoryTest {

    @Test
    public void testSetJedisConnectionFactory() {
        // Arrange
        RedisCacheTransfer redisCacheTransfer = new RedisCacheTransfer();
        JedisConnectionFactory jedisConnectionFactory = new JedisConnectionFactory();

        // Act
        redisCacheTransfer.setJedisConnectionFactory(jedisConnectionFactory);

        // Assert
        assertNotNull(RedisCache.getJedisConnectionFactory());
        assertEquals(jedisConnectionFactory, RedisCache.getJedisConnectionFactory());
    }
}
