package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserNameGreaterThanTest {

    private UserExample userExample;

    @Before
    public void setUp() {
        userExample = new UserExample();
    }

    @Test
    public void testAndUserNameGreaterThan() {
        Criteria criteria = userExample.andUserNameGreaterThan("John");

        // Assertion code goes here
    }
}
