package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.Date;

public class andCreateTimeLessThanOrEqualToTest {

    @Test
    public void testAndCreateTimeLessThanOrEqualTo() {
        UserInfoExample example = new UserInfoExample();
        Criteria criteria = example.andCreateTimeLessThanOrEqualTo(new Date());

        assertNotNull(criteria);
        assertEquals(currentDate, criteria.getCreateTime());
        assertEquals("create_time <= ?", criteria.getAdditionalCriteria());
        assertEquals(1, criteria.getParameters().size());
    }

    @Test
    public void testAndCreateTimeLessThanOrEqualToWithNullValue() {
        UserInfoExample example = new UserInfoExample();
        Criteria criteria = example.andCreateTimeLessThanOrEqualTo(null);

        assertNotNull(criteria);
        assertNull(criteria.getCreateTime());
        assertEquals(null, criteria.getAdditionalCriteria());
    }

    @Test
    public void testAndCreateTimeLessThanOrEqualToWithPastDate() {
        UserInfoExample example = new UserInfoExample();
        Date pastDate = new Date(System.currentTimeMillis() - 1000000);
        Criteria criteria = example.andCreateTimeLessThanOrEqualTo(pastDate);

        assertNotNull(criteria);
        assertEquals(pastDate, criteria.getCreateTime());
        assertEquals("create_time <= ?", criteria.getAdditionalCriteria());
        assertEquals(1, criteria.getParameters().size());
    }
}
