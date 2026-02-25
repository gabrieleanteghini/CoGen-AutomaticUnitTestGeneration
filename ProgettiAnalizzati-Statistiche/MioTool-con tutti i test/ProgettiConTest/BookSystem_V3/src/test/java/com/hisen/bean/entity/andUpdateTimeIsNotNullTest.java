package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUpdateTimeIsNotNullTest {

    private UserInfoExample userInfoExample;

    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }

    @Test
    public void testAndUpdateTimeIsNotNull() {
        Criteria criteria = userInfoExample.andUpdateTimeIsNotNull();
        assertNotNull(criteria);
    }
}
