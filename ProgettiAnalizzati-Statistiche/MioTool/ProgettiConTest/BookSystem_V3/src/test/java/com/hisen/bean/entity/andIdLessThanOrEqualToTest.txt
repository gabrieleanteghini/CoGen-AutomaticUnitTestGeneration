package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andIdLessThanOrEqualToTest {

    private UserInfoExample userInfoExample;

    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }

    @Test
    public void testAndIdLessThanOrEqualTo() {
        Criteria criteria = userInfoExample.andIdLessThanOrEqualTo(10);
        assertNotNull(criteria);
        // Additional assertions can be added here
    }
}
