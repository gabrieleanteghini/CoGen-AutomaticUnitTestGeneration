package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserNameNotBetweenTest {

    private UserExample userExample;

    @Before
    public void setUp() {
        userExample = new UserExample();
    }

    @Test
    public void testAndUserNameNotBetween() {
        Criteria result = userExample.andUserNameNotBetween("value1", "value2");
        assertNotNull(result);
        // Add additional assertions if necessary
    }

}
