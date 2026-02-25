package com.hisen.dao;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class removeObjectTest {

    @Test
    public void testRemoveObject() {
        // Arrange
        RedisCache redisCache = new RedisCache("testCache");
        Object key = "testKey";
        Object value = "testValue";

        // Act
        redisCache.putObject(key, value);
        Object removedValue = redisCache.removeObject(key);

        // Assert
        assertNull(redisCache.getObject(key));
        assertEquals(value, removedValue);
    }

    @Test
    public void testRemoveNonExistingObject() {
        // Arrange
        RedisCache redisCache = new RedisCache("testCache");
        Object key = "nonExistingKey";

        // Act
        Object removedValue = redisCache.removeObject(key);

        // Assert
        assertNull(removedValue);
    }

    @Test
    public void testRemoveObjectFromEmptyCache() {
        // Arrange
        RedisCache redisCache = new RedisCache("testCache");
        Object key = "testKey";

        // Act
        Object removedValue = redisCache.removeObject(key);

        // Assert
        assertNull(removedValue);
    }
}
