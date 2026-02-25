package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserIdEqualToTest {
    private UserExample userExample;

    @Before
    void setUp() {
        userExample = new UserExample();
    }

    @Test
    void testAndUserIdEqualTo() {
        Criteria criteria = userExample.andUserIdEqualTo(10);
        assertNotNull(criteria);
        // Add more assertions if needed
    }
}
