package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserAddressLessThanTest {

    private UserExample userExample;

    @Before
    public void setUp() {
        userExample = new UserExample();
    }

    @Test
    public void testAndUserAddressLessThan() {
        Criteria criteria = userExample.andUserAddressLessThan("someValue");
        assertNotNull(criteria);
        // Add additional assertions as needed.
    }
}
