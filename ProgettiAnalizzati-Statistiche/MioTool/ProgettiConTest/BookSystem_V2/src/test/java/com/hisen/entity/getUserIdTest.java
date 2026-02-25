package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.UserKey;

public class getUserIdTest {

    private UserKey userKey;

    @Before
    public void setUp() {
        userKey = new UserKey();
    }

    @Test
    public void testGetUserId() {
        // Test when userId is null
        assertNull(userKey.getUserId());
        
        // Test when userId is not null
        Integer expectedUserId = 10;
        userKey.setUserId(expectedUserId);
        assertEquals(expectedUserId, userKey.getUserId());
    }
}
