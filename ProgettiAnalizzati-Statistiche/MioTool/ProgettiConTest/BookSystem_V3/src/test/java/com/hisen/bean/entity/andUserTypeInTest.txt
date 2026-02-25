package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*; 
import org.junit.jupiter.api.*;

import java.util.*;

public class andUserTypeInTest {

    @Test
    public void testAndUserTypeIn() {
        UserInfoExample.UserInfoExample.Criteria criteria = new UserInfoExample.UserInfoExample.Criteria();

        List<Integer> values = Arrays.asList(1, 2, 3);
        UserInfoExample.UserInfoExample.Criteria result = criteria.andUserTypeIn(values);

        assertNotNull(result);
        assertEquals(values, result.values);
        assertEquals("user_type in", result.property);
        assertEquals("userType", result.column);
    }
}
