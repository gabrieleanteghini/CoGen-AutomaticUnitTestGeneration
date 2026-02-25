package com.hisen.dao;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class getSizeTest {

    private RedisCache redisCache;

    @Before
    void setUp() {
        redisCache = new RedisCache("testCache");
    }

    @Test
    public void getSize_shouldReturnZero_whenCacheIsEmpty() {
        int result = redisCache.getSize();
        assertEquals(0, result);
    }

    @Test
    public void getSize_shouldReturnCorrectSize_whenCacheIsNotEmpty() {
        redisCache.putObject("key1", "value1");
        redisCache.putObject("key2", "value2");
        int result = redisCache.getSize();
        assertEquals(2, result);
    }

    @Test
    void getSize_shouldReturnZero_whenCacheIsEmptyAfterClear() {
        redisCache.putObject("key1", "value1");
        redisCache.putObject("key2", "value2");
        redisCache.clear();
        int result = redisCache.getSize();
        assertEquals(0, result);
    }

    @Test
    void getSize_shouldReturnCorrectSize_whenCacheIsEmptyAfterMultipleClears() {
        redisCache.putObject("key1", "value1");
        redisCache.putObject("key2", "value2");
        redisCache.clear();
        redisCache.putObject("key3", "value3");
        redisCache.putObject("key4", "value4");
        redisCache.clear();
        redisCache.putObject("key5", "value5");
        int result = redisCache.getSize();
        assertEquals(1, result);
    }

    @Test
    void getSize_shouldReturnZero_whenCacheIsEmptyAfterMultipleClears() {
        redisCache.putObject("key1", "value1");
        redisCache.putObject("key2", "value2");
        redisCache.clear();
        redisCache.putObject("key3", "value3");
        redisCache.putObject("key4", "value4");
        redisCache.clear();
        redisCache.putObject("key5", "value5");
        redisCache.clear();
        int result = redisCache.getSize();
        assertEquals(0, result);
    }
}
