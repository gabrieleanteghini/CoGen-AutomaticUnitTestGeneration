package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andGenderGreaterThanTest {

    private UserInfoExample userInfoExample;

    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }

    @Test
    public void testAndGenderGreaterThan() {
        Criteria criteria = userInfoExample.andGenderGreaterThan(5);
        assertNotNull(criteria);
        // Add additional assertions as needed
    }
}
