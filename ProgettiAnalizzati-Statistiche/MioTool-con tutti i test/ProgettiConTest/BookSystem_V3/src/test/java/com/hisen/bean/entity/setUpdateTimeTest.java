package com.hisen.bean.entity;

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

import com.hisen.bean.entity.UserInfo;
import com.hisen.bean.entity.AppointmentExample.Criteria;

public class setUpdateTimeTest {

    private UserInfo userInfo;

    @Before
    public void setUp() {
        userInfo = new UserInfo();
    }

    @Test
    public void testSetUpdateTime() {
        // Test case 1
        Date updateTime = new Date(0);
        userInfo.setUpdateTime(updateTime);
        assertEquals(updateTime, userInfo.getUpdateTime());

        // Test case 2
        updateTime = null;
        userInfo.setUpdateTime(updateTime);
        assertEquals(updateTime, userInfo.getUpdateTime());
    }
}
