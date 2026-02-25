package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserNumberNotLikeTest {
    private UserExample userExample;

    @Before
    public void setUp() {
        userExample = new UserExample();
    }

    @Test
    public void testAndUserNumberNotLike() {
        Criteria result = userExample.andUserNumberNotLike("value");

        assertNotNull(result);
        assertEquals("user_number not like", result.getCriterion());
        assertEquals("value", result.getValue());
        assertEquals("userNumber", result.getProperty());
    }
}
