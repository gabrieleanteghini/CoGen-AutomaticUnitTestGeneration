package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserIdGreaterThanOrEqualToTest {

    @Test
    public void testAndUserIdGreaterThanOrEqualTo() {
        // Create a UserExample object
        UserExample userExample = new UserExample();

        // Call the method andUserIdGreaterThanOrEqualTo() with some input value
        Criteria criteria = userExample.andUserIdGreaterThanOrEqualTo(10);

        // Assertion
        assertNotNull(criteria);
        // Add additional assertions if needed
    }
}
