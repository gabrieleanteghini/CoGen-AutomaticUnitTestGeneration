package com.hisen.bean.dto;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import java.sql.Date;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class setUserTypeTest {

    private UserInfoLoginDto userInfo;

    @Before
    public void setUp() {
        userInfo = new UserInfoLoginDto();
    }

    @Test
    public void testSetUserType() {
        // Test when user type is null
        userInfo.setUserType(null);
        assertNull(userInfo.getUserType());

        // Test when user type is positive
        userInfo.setUserType(1);
        assertEquals(1, userInfo.getUserType());

        // Test when user type is negative
        userInfo.setUserType(-1);
        assertEquals(-1, userInfo.getUserType());
    }
}
