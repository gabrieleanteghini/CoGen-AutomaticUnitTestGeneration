package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class andPwdEqualToTest {

    @Test
    public void testAndPwdEqualTo() {
        UserInfoExample example = new UserInfoExample();
        UserInfoExample.Criteria criteria = example.andPwdEqualTo("password");

        assertNotNull(criteria);
        // Add more assertions as needed
    }

}
