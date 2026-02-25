package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserNameLessThanTest {

    private UserExample userExample;

    @Before
    public void setUp() {
        userExample = new UserExample();
    }

    @Test
    public void testAndUserNameLessThan() {
        Criteria criteria = userExample.andUserNameLessThan("test");

        assertNotNull(criteria);
        // Add additional assertions if necessary
    }

}
