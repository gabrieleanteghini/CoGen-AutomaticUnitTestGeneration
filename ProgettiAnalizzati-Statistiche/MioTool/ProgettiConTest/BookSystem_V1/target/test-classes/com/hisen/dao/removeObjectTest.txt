package com.hisen.dao;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class removeObjectTest {

    @Test
    public void testRemoveObject() {
        // Create a RedisCache instance
        RedisCache redisCache = new RedisCache("testCache");

        // Add a test object to the cache
        Object key = "testKey";
        Object value = "testValue";
        redisCache.putObject(key, value);

        // Remove the test object from the cache
        Object removedValue = redisCache.removeObject(key);

        // Verify that the removed object is the same as the added object
        assertEquals(value, removedValue);
    }
    
    @Test
    public void testRemoveNonExistentObject() {
        // Create a RedisCache instance
        RedisCache redisCache = new RedisCache("testCache");

        // Remove a non-existent object from the cache
        Object key = "nonExistentKey";
        Object removedValue = redisCache.removeObject(key);

        // Verify that the removed value is null
        assertNull(removedValue);
    }

}
