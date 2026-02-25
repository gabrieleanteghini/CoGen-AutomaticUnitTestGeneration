package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserNameGreaterThanOrEqualToTest {

    private UserExample userExample;

    @Before
    void setUp() {
        userExample = new UserExample();
    }

    @Test
    void testAndUserNameGreaterThanOrEqualTo() {
        Criteria result = userExample.andUserNameGreaterThanOrEqualTo("test");

        // Assert statements
        assertNotNull(result);
        // Additional assertions if necessary
    }
}
