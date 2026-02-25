package com.hisen.dao;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.redis.connection.jedis.JedisConnectionFactory;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
public class setJedisConnectionFactoryTest {

    @MockBean
    private JedisConnectionFactory jedisConnectionFactory;

    @Autowired
    private RedisCacheTransfer redisCacheTransfer;

    @Test
    public void testSetJedisConnectionFactory() {
        assertNotNull(jedisConnectionFactory, "JedisConnectionFactory should not be null");

        redisCacheTransfer.setJedisConnectionFactory(jedisConnectionFactory);

        verifyStatic(RedisCache.class);
        RedisCache.setJedisConnectionFactory(jedisConnectionFactory);
    }

    @Test
    public void testSetJedisConnectionFactoryWithNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            redisCacheTransfer.setJedisConnectionFactory(null);
        });
    }

    @Test
    public void testSetJedisConnectionFactorySuccess() {
        JedisConnectionFactory newConnectionFactory = mock(JedisConnectionFactory.class);

        redisCacheTransfer.setJedisConnectionFactory(newConnectionFactory);

        verifyStatic(RedisCacheTransfer.class);
        RedisCacheTransfer.setJedisConnectionFactory(newConnectionFactory);
    }
}
