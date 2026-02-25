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

public class getUserPhoneTest {

    private User user;

    @Before
    public void setUp() {
        user = new User();
    }

    @Test
    public void testGetUserPhone() {
        assertNull(user.getUserPhone());

        String phone = "1234567890";
        user.setUserPhone(phone);
        assertEquals(phone, user.getUserPhone());

        user.setUserPhone(null);
        assertNull(user.getUserPhone());

        user.setUserPhone("");
        assertEquals("", user.getUserPhone());

        phone = "9876543210";
        user.setUserPhone(phone);
        assertEquals(phone, user.getUserPhone());
    }
}
