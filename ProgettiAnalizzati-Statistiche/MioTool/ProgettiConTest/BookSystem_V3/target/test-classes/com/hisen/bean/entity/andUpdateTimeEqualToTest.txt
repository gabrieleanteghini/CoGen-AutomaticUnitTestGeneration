package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.Date;

public class andUpdateTimeEqualToTest {

    @Test
    public void testUpdateTimeEqualTo() {
        UserInfoExample.Criteria criteria = new UserInfoExample.Criteria();
        Date value = new Date();

        UserInfoExample.Criteria result = criteria.andUpdateTimeEqualTo(value);

        assertSame(criteria, result);
    }

    @Test
    public void testUpdateTimeEqualTo_NullValue() {
        UserInfoExample.Criteria criteria = new UserInfoExample.Criteria();

        UserInfoExample.Criteria result = criteria.andUpdateTimeEqualTo(null);

        assertSame(criteria, result);
    }

    @Test
    public void testUpdateTimeEqualTo_SameValue() {
        UserInfoExample.Criteria criteria = new UserInfoExample.Criteria();
        Date value = new Date();
        criteria.setUpdateTime(value);

        UserInfoExample.Criteria result = criteria.andUpdateTimeEqualTo(value);

        assertSame(criteria, result);
    }

    @Test
    public void testUpdateTimeEqualTo_DifferentValue() {
        UserInfoExample.Criteria criteria = new UserInfoExample.Criteria();
        Date value1 = new Date();
        criteria.setUpdateTime(value1);
        Date value2 = new Date(value1.getTime() + 1000); // add 1 second

        UserInfoExample.Criteria result = criteria.andUpdateTimeEqualTo(value2);

        assertNotSame(criteria, result);
        assertEquals(value2, criteria.getUpdateTime());
    }
}
