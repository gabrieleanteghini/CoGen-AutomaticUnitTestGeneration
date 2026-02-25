package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andLastTimeIsNotNullTest {

    private UserInfoExample userInfoExample;

    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }

    @Test
    public void testAndLastTimeIsNotNull() {
        Criteria result = userInfoExample.andLastTimeIsNotNull();
        assertNotNull(result);
    }

}
