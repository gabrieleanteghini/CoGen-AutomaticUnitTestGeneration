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

public class setAgeTest {

    private UserInfo userInfo;

    @Before
    public void setUp() {
        userInfo = new UserInfo();
    }

    @Test
    public void testSetAge() {
        // Test when age is null
        userInfo.setAge(null);
        assertNull(userInfo.getAge());

        // Test when age is positive
        Integer age = 25;
        userInfo.setAge(age);
        assertEquals(age, userInfo.getAge());

        // Test when age is negative
        age = -25;
        userInfo.setAge(age);
        assertEquals(age, userInfo.getAge());
    }
}
