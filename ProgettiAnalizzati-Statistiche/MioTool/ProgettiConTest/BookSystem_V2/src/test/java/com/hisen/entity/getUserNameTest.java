package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.User;

public class getUserNameTest {

    private User user;

    @Before
    public void setUp() {
        user = new User();
    }

    @Test
    public void testGetUserName() {
        assertNull(user.getUserName());
    }

    @Test
    public void testSetUserName() {
        String userName = "John Doe";
        user.setUserName(userName);
        assertEquals(userName, user.getUserName());
    }

}
