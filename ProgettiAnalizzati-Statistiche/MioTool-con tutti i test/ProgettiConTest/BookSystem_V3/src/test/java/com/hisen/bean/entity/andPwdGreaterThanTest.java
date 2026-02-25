package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andPwdGreaterThanTest {

    private UserInfoExample userInfoExample;

    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }

    @Test
    public void testAndPwdGreaterThan() {
        Criteria criteria = userInfoExample.andPwdGreaterThan("12345");
        assertNotNull(criteria);
        // Add assertions for the expected behavior of the method here
    }
}
