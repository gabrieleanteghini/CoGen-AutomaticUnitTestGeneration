package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.Date;

public class andLastTimeEqualToTest {

    @Test
    public void testAndLastTimeEqualTo() {
        UserInfoExample userInfoExample = new UserInfoExample();
        Criteria criteria = userInfoExample.andLastTimeEqualTo(new Date());

        assertNotNull(criteria);
        // Add more assertions here
    }

    @Test
    public void testAndLastTimeEqualTo_NullValue() {
        UserInfoExample userInfoExample = new UserInfoExample();
        Criteria criteria = userInfoExample.andLastTimeEqualTo(null);

        assertNotNull(criteria);
        // Add assertions for handling null value
    }

    @Test
    public void testAndLastTimeEqualTo_DifferentValue() {
        UserInfoExample userInfoExample = new UserInfoExample();
        Date value = new Date(1234567890); // A different date value than the one used in existing test
        Criteria criteria = userInfoExample.andLastTimeEqualTo(value);

        assertNotNull(criteria);
        // Add assertions for handling different date value
    }

    // Add more tests for other scenarios if needed
}
