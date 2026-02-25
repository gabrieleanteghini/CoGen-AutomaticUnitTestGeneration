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

public class getNameTest {

    private UserInfoLoginDto userInfo;

    @Before
    public void setUp() {
        userInfo = new UserInfoLoginDto();
        userInfo.setName("John");
    }

    @Test
    public void testGetName() {
        String expectedName = "John";
        String actualName = userInfo.getName();

        assertEquals(expectedName, actualName);
    }
}
