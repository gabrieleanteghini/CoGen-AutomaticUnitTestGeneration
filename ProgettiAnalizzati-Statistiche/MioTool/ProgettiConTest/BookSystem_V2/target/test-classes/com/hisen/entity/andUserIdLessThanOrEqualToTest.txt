package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserIdLessThanOrEqualToTest {

    private UserExample userExample;

    @Before
    public void setUp() {
        userExample = new UserExample();
    }

    @Test
    public void testAndUserIdLessThanOrEqualTo() {
        Criteria criteria = userExample.andUserIdLessThanOrEqualTo(10);
        assertNotNull(criteria);
        // Add assertions here as needed
    }
}
