package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andIdGreaterThanOrEqualToTest {

    @Test
    public void testAndIdGreaterThanOrEqualTo() {
        UserInfoExample.Criteria criteria = new UserInfoExample.Criteria();
        Integer value = 10;
        UserInfoExample.Criteria result = criteria.andIdGreaterThanOrEqualTo(value);
        assertEquals(criteria, result);
        assertEquals("id >=", criteria.getCriterion());
        assertEquals(value, criteria.getValue());
        assertEquals("id", criteria.getProperty());
    }
}
