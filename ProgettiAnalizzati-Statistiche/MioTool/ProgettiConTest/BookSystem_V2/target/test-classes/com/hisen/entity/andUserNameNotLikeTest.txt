package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Before;
import org.junit.jupiter.api.Test;

public class andUserNameNotLikeTest {

    private UserExample userExample;

    @Before
    public void setUp() {
        userExample = new UserExample();
    }

    @Test
    public void testAndUserNameNotLike() {
        String value = "example";
        Criteria result = userExample.andUserNameNotLike(value);
        assertNotNull(result);
        // Add additional assertions if necessary
    }
}
