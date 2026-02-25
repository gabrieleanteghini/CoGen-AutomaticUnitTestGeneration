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

public class getUserNumberTest {

    private UserKey userKey;

    @Before
    public void setUp() {
        userKey = new UserKey();
    }

    @Test
    public void testGetUserNumber() {
        // Set the value of userNumber property
        userKey.setUserNumber("123456");

        // Get the value of userNumber property and assert that it's equal to the expected value
        assertEquals("123456", userKey.getUserNumber());
    }

}
