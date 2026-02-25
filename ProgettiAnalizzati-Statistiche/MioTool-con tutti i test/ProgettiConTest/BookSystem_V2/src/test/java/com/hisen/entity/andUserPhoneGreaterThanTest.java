package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserPhoneGreaterThanTest {

    private UserExample userExample;

    @Before
    public void setUp() {
        userExample = new UserExample();
    }

    @Test
    public void testAndUserPhoneGreaterThan() {
        UserExample.Criteria result = userExample.andUserPhoneGreaterThan("1234567890");
        
        // Assert expected values using junit assertions
        assertNotNull(result);
        // Add more assertions if needed
    }
}
