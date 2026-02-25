package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andAgeLessThanOrEqualToTest {

    private UserInfoExample userInfoExample;

    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }

    @Test
    public void testAndAgeLessThanOrEqualTo() {
        Criteria result = userInfoExample.andAgeLessThanOrEqualTo(100);
        assertNotNull(result);
        // Add more assertions or test cases as needed
    }

}
