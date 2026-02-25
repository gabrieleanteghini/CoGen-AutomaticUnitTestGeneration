package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Before;
import org.junit.jupiter.api.Test;

public class andPwdNotLikeTest {
    
    private UserInfoExample userInfoExample;
    
    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }
    
    // Test for andPwdNotLike method
    @Test
    public void testAndPwdNotLike() {
        Criteria criteria = userInfoExample.andPwdNotLike("abc");
        assertNotNull(criteria);
        // Add additional assertions as needed
    }
}
