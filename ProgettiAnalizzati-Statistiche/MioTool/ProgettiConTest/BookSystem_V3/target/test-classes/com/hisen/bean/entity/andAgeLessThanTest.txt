package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andAgeLessThanTest {

    private UserInfoExample userInfoExample;

    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }

    @Test
    public void testAndAgeLessThan() {
        Criteria result = userInfoExample.andAgeLessThan(25);
        // Your assertions here
    }

}
