package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andIdEqualToTest {

    private UserInfoExample userInfoExample;

    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }

    @Test
    public void testAndIdEqualTo() {
        Criteria criteria = userInfoExample.andIdEqualTo(123);

        // Assert statements
        // ...
        // your assertions here
        // ...
    }
}
