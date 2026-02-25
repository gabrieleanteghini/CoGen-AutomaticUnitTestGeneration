package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.Date;

public class andCreateTimeGreaterThanOrEqualToTest {

    private UserInfoExample userInfoExample;
    private Criteria criteria;

    @Before
    public void setup() {
        userInfoExample = new UserInfoExample();
        criteria = new Criteria();
    }

    @Test
    public void testAndCreateTimeGreaterThanOrEqualTo() {
        Date value = new Date();
        Criteria result = userInfoExample.andCreateTimeGreaterThanOrEqualTo(value);
        
        assertEquals(criteria, result);
        assertNotNull(criteria);
        assertNotNull(result);
    }

    @Test
    public void testAndCreateTimeGreaterThanOrEqualTo_NullValue() {
        Date value = null;
        Criteria result = userInfoExample.andCreateTimeGreaterThanOrEqualTo(value);

        assertEquals(criteria, result);
        assertNotNull(criteria);
        assertNotNull(result);
    }

    @Test
    public void testAndCreateTimeGreaterThanOrEqualTo_EarlierDate() {
        Date value = new Date(2022, 1, 1); // A date earlier than the current date
        Criteria result = userInfoExample.andCreateTimeGreaterThanOrEqualTo(value);

        assertEquals(criteria, result);
        assertNotNull(criteria);
        assertNotNull(result);
    }

    @Test
    public void testAndCreateTimeGreaterThanOrEqualTo_LaterDate() {
        Date value = new Date(2023, 1, 1); // A date later than the current date
        Criteria result = userInfoExample.andCreateTimeGreaterThanOrEqualTo(value);

        assertEquals(criteria, result);
        assertNotNull(criteria);
        assertNotNull(result);
    }
}
