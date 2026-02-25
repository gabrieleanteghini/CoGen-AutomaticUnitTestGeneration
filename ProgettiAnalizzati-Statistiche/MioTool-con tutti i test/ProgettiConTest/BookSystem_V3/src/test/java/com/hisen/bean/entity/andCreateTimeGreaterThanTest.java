package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.Calendar;
import java.util.Date;

public class andCreateTimeGreaterThanTest {

    private UserInfoExample userInfoExample;

    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }
    
    @Test
    public void testAndCreateTimeGreaterThan() {
        Date value = new Date(); // Provide appropriate value for testing

        Criteria result = userInfoExample.andCreateTimeGreaterThan(value);

        assertNotNull(result);
        // Add more assertions if necessary
    }

    @Test
    public void testAndCreateTimeGreaterThan_NullValue() {
        Date value = null;

        Criteria result = userInfoExample.andCreateTimeGreaterThan(value);

        assertNotNull(result);
        // Add more assertions if necessary
    }

    @Test
    public void testAndCreateTimeGreaterThan_EarlierDate() {
        Date value = getDateOneDayEarlier();

        Criteria result = userInfoExample.andCreateTimeGreaterThan(value);

        assertNotNull(result);
        // Add more assertions if necessary
    }

    @Test
    public void testAndCreateTimeGreaterThan_SameDate() {
        Date value = new Date();

        Criteria result = userInfoExample.andCreateTimeGreaterThan(value);

        assertNotNull(result);
        // Add more assertions if necessary
    }

    @Test
    public void testAndCreateTimeGreaterThan_LaterDate() {
        Date value = getDateOneDayLater();

        Criteria result = userInfoExample.andCreateTimeGreaterThan(value);

        assertNotNull(result);
        // Add more assertions if necessary
    }

    private Date getDateOneDayEarlier() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_YEAR, -1);
        return calendar.getTime();
    }

    private Date getDateOneDayLater() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_YEAR, 1);
        return calendar.getTime();
    }
}
