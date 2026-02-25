package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import com.hisen.bean.entity.UserInfoExample.Criteria;

public class andIdLessThanTest {

    private UserInfoExample userInfoExample;

    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }

    @Test
    public void testAndIdLessThan() {
        Criteria criteria = userInfoExample.andIdLessThan(10);
        assertNotNull(criteria);
        // Add additional assertions here if necessary
    }

}
