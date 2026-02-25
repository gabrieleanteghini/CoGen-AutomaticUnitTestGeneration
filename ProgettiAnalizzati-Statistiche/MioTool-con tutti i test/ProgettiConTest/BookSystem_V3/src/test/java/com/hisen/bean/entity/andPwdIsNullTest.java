package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andPwdIsNullTest {
    
    private UserInfoExample userInfoExample;
    private UserInfoExample.Criteria criteria;
    
    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
        criteria = userInfoExample.new Criteria();
    }
    
    @Test
    public void testAndPwdIsNull() {
        UserInfoExample.Criteria result = criteria.andPwdIsNull();
        
        assertNotNull(result);
    }
}
