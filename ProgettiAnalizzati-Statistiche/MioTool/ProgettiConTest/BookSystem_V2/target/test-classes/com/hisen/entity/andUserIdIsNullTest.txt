package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserIdIsNullTest {

    private UserExample userExample;

    @Before
    public void setup() {
        userExample = new UserExample();
    }

    @Test
    public void testAndUserIdIsNull() {
        Criteria result = userExample.andUserIdIsNull();
        assertNotNull(result);
        // Add more assertions here if necessary
    }
}
