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

public class getUserTypeTest {

    @Test
    public void testGetUserType() {
        UserInfoLoginDto userInfo = new UserInfoLoginDto();

        // Test 1: UserType is null
        assertNull(userInfo.getUserType());
        
        // Test 2: UserType is 0
        userInfo.setUserType(0);
        assertEquals(0, userInfo.getUserType());

        // Test 3: UserType is a positive integer
        userInfo.setUserType(5);
        assertEquals(5, userInfo.getUserType());

        // Test 4: UserType is a negative integer
        userInfo.setUserType(-10);
        assertEquals(-10, userInfo.getUserType());
    }
}
