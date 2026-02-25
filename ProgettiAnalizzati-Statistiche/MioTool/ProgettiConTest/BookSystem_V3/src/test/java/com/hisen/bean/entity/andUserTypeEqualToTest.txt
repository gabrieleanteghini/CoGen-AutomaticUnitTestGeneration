package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserTypeEqualToTest {

    private UserInfoExample userInfoExample;

    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }

    @Test
    public void testAndUserTypeEqualTo() {
        Criteria result = userInfoExample.andUserTypeEqualTo(10);
        assertNotNull(result);
        // Add more assertions here if necessary
    }

}
