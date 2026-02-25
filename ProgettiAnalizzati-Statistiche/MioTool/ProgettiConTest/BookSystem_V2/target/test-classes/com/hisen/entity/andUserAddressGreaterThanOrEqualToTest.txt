package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserAddressGreaterThanOrEqualToTest {
    private UserExample userExample;

    @Before
    public void setUp() {
        userExample = new UserExample();
    }

    @Test
    public void testAndUserAddressGreaterThanOrEqualTo() {
        Criteria criteria = userExample.andUserAddressGreaterThanOrEqualTo("value");

        assertNotNull(criteria);
        // additional assertions if necessary
    }
}
