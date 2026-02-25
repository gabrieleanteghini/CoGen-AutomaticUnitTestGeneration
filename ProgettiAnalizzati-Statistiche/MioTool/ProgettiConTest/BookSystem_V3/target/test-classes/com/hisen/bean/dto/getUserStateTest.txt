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

public class getUserStateTest {

    private UserInfoLoginDto userInfo;

    @Before
    public void setUp() {
        // Initialize the UserInfoLoginDto object
        userInfo = new UserInfoLoginDto();
    }

    @Test
    public void testGetUserState() {
        // Set the user state to a specific value
        userInfo.setUserState(1);

        // Call the getUserState() method and assert the return value
        assertEquals(1, userInfo.getUserState());

        // Change the user state to a different value and assert the return value
        userInfo.setUserState(0);
        assertEquals(0, userInfo.getUserState());
    }
}
