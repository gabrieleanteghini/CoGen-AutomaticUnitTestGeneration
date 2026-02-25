package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class andPwdLikeTest {

    @Test
    public void testAndPwdLike() {
        UserInfoExample userInfoExample = new UserInfoExample();
        Criteria criteria = userInfoExample.andPwdLike("test");

        assertNotNull(criteria);
        // Add assertion for the expected result here (if any)
    }
}
