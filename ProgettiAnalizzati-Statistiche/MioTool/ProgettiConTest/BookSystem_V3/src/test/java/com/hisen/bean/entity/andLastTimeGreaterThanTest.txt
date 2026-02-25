package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.Date;

public class andLastTimeGreaterThanTest {

    private UserInfoExample userInfoExample;

    @Before
    public void setup() {
        userInfoExample = new UserInfoExample();
    }

    @Test
    public void testAndLastTimeGreaterThan() {
        Date date = new Date();

        Criteria result = userInfoExample.andLastTimeGreaterThan(date);

        assertNotNull(result);
    }

    @Test
    public void testAndLastTimeGreaterThan_NullDate() {
        Date date = null;

        Criteria result = userInfoExample.andLastTimeGreaterThan(date);

        assertNotNull(result);
    }

    @Test
    public void testAndLastTimeGreaterThan_FutureDate() {
        Date date = new Date(System.currentTimeMillis() + 86400000); // Tomorrow's date

        Criteria result = userInfoExample.andLastTimeGreaterThan(date);

        assertNotNull(result);
    }

    @Test
    public void testAndLastTimeGreaterThan_PastDate() {
        Date date = new Date(System.currentTimeMillis() - 86400000); // Yesterday's date

        Criteria result = userInfoExample.andLastTimeGreaterThan(date);

        assertNotNull(result);
    }
}
