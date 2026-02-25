package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andAgeNotEqualToTest {
    private UserInfoExample example;

    @Before
    public void setUp() {
        example = new UserInfoExample();
    }

    @Test
    public void testAndAgeNotEqualTo() {
        Criteria criteria = example.andAgeNotEqualTo(20);
        assertNotNull(criteria);
        // Add your assertions here
    }
}
