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

public class setUserPhoneTest {

    private static User user;

    @Before
    public void setUp() {
        user = new User();
    }

    @Test
    public void testSetUserPhone() {
        String userPhone = "1234567890";
        user.setUserPhone(userPhone);
        assertEquals(userPhone, user.getUserPhone());
    }

    @Test
    public void testSetUserPhoneNull() {
        String userPhone = null;
        user.setUserPhone(userPhone);
        assertNull(user.getUserPhone());
    }

    @Test
    public void testSetUserPhoneEmpty() {
        String userPhone = "";
        user.setUserPhone(userPhone);
        assertEquals(userPhone, user.getUserPhone());
    }

    @Test
    public void testSetUserPhoneTrim() {
        String userPhone = "  1234567890  ";
        user.setUserPhone(userPhone);
        assertEquals("1234567890", user.getUserPhone());
    }

    @Test
    public void testSetUserPhoneMaxLength() {
        String userPhone = "12345678901234567890";
        user.setUserPhone(userPhone);
        assertEquals(userPhone, user.getUserPhone());
    }
}
