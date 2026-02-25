package com.hisen.entity;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import java.sql.Date;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.UserKey;

public class setUserIdTest {

    private UserKey userKey;

    @Before
    public void setup() {
        userKey = new UserKey();
    }

    @Test
    public void testSetUserId() {
        // Test when userId is null
        Integer userId = null;
        userKey.setUserId(userId);
        assertNull(userKey.getUserId());

        // Test when userId is not null
        userId = 10;
        userKey.setUserId(userId);
        assertEquals(userId, userKey.getUserId());
    }
}
