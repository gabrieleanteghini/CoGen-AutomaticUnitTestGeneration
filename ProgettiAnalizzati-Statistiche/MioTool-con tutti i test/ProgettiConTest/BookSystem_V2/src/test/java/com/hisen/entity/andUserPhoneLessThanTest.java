package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserPhoneLessThanTest {

    @Before
    public void setUp() {
        // Initialize test dependencies
    }

    @AfterEach
    public void tearDown() {
        // Clear test dependencies
    }

    @Test
    public void testAndUserPhoneLessThan() {
        UserExample example = new UserExample();
        String value = "10";
        Criteria result = example.andUserPhoneLessThan(value);
        
        // Assertions
        assertNotNull(result);
        // Add more assertions if necessary
    }
}
