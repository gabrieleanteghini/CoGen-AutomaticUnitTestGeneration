package com.hisen.dao;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getReadWriteLockTest {

    private RedisCache redisCache;

    @Before
    public void setUp() {
        redisCache = new RedisCache("test");
    }

    @Test
    public void testGetReadWriteLock() {
        ReadWriteLock lock = redisCache.getReadWriteLock();
        assertNotNull(lock);
    }

    @Test
    public void testGetReadWriteLockNotNull() {
        ReadWriteLock lock = redisCache.getReadWriteLock();
        assertNotNull(lock);
    }

    @Test
    public void testGetReadWriteLockSameInstance() {
        ReadWriteLock lock1 = redisCache.getReadWriteLock();
        ReadWriteLock lock2 = redisCache.getReadWriteLock();
        assertSame(lock1, lock2);
    }

    @Test
    public void testGetReadWriteLockNotNull() {
        ReadWriteLock lock = redisCache.getReadWriteLock();
        assertNotNull(lock);
    }

    @Test
    public void testGetReadWriteLockSameInstance() {
        ReadWriteLock lock1 = redisCache.getReadWriteLock();
        ReadWriteLock lock2 = redisCache.getReadWriteLock();
        assertSame(lock1, lock2);
    }
}
