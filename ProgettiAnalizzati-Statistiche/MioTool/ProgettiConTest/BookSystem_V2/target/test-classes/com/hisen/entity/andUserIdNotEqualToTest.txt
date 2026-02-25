package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserIdNotEqualToTest {

    private UserExample userExample;

    @Before
    public void setUp() {
        userExample = new UserExample();
    }

    @Test
    public void testAndUserIdNotEqualTo() {
        Criteria result = userExample.andUserIdNotEqualTo(10);
        assertNotNull(result);
        // Add additional assertions if needed
    }
}
