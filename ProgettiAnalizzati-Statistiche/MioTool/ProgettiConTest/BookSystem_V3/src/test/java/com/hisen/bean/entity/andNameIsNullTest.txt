package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andNameIsNullTest {

    private UserInfoExample userInfoExample;

    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }

    @Test
    public void testAndNameIsNull() {
        Criteria criteria = userInfoExample.andNameIsNull();
        assertNotNull(criteria);
        // add more assertions if needed
    }
}
