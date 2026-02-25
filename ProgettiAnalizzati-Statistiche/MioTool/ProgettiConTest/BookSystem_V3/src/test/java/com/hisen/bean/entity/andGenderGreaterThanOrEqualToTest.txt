package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Before;
import org.junit.jupiter.api.Test;

public class andGenderGreaterThanOrEqualToTest {

    private UserInfoExample userInfoExample;

    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }

    @Test
    public void testAndGenderGreaterThanOrEqualTo() {
        Criteria criteria = userInfoExample.andGenderGreaterThanOrEqualTo(1);
        assertNotNull(criteria);
        // Add additional assertions if necessary
    }

}
