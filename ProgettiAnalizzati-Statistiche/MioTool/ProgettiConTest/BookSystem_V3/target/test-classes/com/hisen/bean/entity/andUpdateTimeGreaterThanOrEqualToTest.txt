package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

import java.util.Date;

public class andUpdateTimeGreaterThanOrEqualToTest {

    @Test
    public void testAndUpdateTimeGreaterThanOrEqualTo() {
        UserInfoExample example = new UserInfoExample();
        UserInfoExample.Criteria criteria = example.andUpdateTimeGreaterThanOrEqualTo(new Date());
        assertNotNull(criteria);
        // Add additional assertions here if necessary
    }

    @Test
    public void testAndUpdateTimeGreaterThanOrEqualToWithNullDate() {
        UserInfoExample example = new UserInfoExample();
        UserInfoExample.Criteria criteria = example.andUpdateTimeGreaterThanOrEqualTo(null);
        assertNotNull(criteria);
        // Add additional assertions here if necessary
    }

    @Test
    public void testAndUpdateTimeGreaterThanOrEqualToWithPastDate() {
        UserInfoExample example = new UserInfoExample();
        Date pastDate = new Date(System.currentTimeMillis() - 10000);
        UserInfoExample.Criteria criteria = example.andUpdateTimeGreaterThanOrEqualTo(pastDate);
        assertNotNull(criteria);
        // Add additional assertions here if necessary
    }

    @Test
    public void testAndUpdateTimeGreaterThanOrEqualToWithFutureDate() {
        UserInfoExample example = new UserInfoExample();
        Date futureDate = new Date(System.currentTimeMillis() + 10000);
        UserInfoExample.Criteria criteria = example.andUpdateTimeGreaterThanOrEqualTo(futureDate);
        assertNotNull(criteria);
        // Add additional assertions here if necessary
    }
}
