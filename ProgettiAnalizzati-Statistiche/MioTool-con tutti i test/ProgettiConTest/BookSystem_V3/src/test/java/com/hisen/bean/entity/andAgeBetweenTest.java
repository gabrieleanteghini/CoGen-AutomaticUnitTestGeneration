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

import com.hisen.bean.entity.AppointmentExample.Criteria;

public class andAgeBetweenTest {

    private UserInfoExample userInfoExample;

    @Before
    public void setup() {
        userInfoExample = new UserInfoExample();
    }

    @Test
    public void testAndAgeBetween() {
        Integer value1 = 10;
        Integer value2 = 20;
        Criteria result = userInfoExample.andAgeBetween(value1, value2);
        assertNotNull(result);
        // Add additional assertions here if needed
    }
}
