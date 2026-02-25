package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.Date;

public class andUpdateTimeNotEqualToTest {

    private UserInfoExample userInfoExample;

    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }

    @Test
    public void testAndUpdateTimeNotEqualTo() {
        Date value = new Date(); // Provide an appropriate test value

        Criteria result = userInfoExample.andUpdateTimeNotEqualTo(value);

        assertNotNull(result);
        // Add additional assertions as needed
    }

    @Test
    public void testAndUpdateTimeNotEqualTo_NullValue() {
        Date value = null; // Test with null value

        Criteria result = userInfoExample.andUpdateTimeNotEqualTo(value);

        assertNotNull(result);
        // Add additional assertions as needed
    }

    @Test
    public void testAndUpdateTimeNotEqualTo_DateBeforeUpdateTime() {
        Date value = new Date(); // Provide a date that is before the update time

        Criteria result = userInfoExample.andUpdateTimeNotEqualTo(value);

        assertNotNull(result);
        // Add additional assertions as needed
    }

    @Test
    public void testAndUpdateTimeNotEqualTo_DateEqualUpdateTime() {
        Date value = userInfoExample.getUpdateTime(); // Provide the same update time

        Criteria result = userInfoExample.andUpdateTimeNotEqualTo(value);

        assertNotNull(result);
        // Add additional assertions as needed
    }
}
