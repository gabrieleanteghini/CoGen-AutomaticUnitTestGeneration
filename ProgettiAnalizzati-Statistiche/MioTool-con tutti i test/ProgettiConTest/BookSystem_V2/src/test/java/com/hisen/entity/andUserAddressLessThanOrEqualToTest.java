package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;


public class andUserAddressLessThanOrEqualToTest {

    private UserExample userExample;

    @Before
    public void setup() {
        userExample = new UserExample();
    }

    @Test
    public void testAndUserAddressLessThanOrEqualTo() {
        String value = "exampleValue";
        UserExample.Criteria result = userExample.andUserAddressLessThanOrEqualTo(value);

        assertNotNull(result);
        // Add more assertions if necessary
    }
}
