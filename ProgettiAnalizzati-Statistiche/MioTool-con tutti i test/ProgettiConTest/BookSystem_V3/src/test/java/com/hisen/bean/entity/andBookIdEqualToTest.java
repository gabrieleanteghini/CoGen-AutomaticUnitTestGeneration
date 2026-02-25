package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andBookIdEqualToTest {

    private AppointmentExample example;

    @Before
    public void setUp() {
        example = new AppointmentExample();
    }

    @Test
    public void testAndBookIdEqualTo() {
        // Test 1
        Criteria criteria1 = example.andBookIdEqualTo(2);
        assertNotNull(criteria1);
        // Add more assertions if necessary

        // Test 2
        Criteria criteria2 = example.andBookIdEqualTo(5);
        assertNotNull(criteria2);
        // Add more assertions if necessary

        // Test 3
        Criteria criteria3 = example.andBookIdEqualTo(null);
        assertNotNull(criteria3);
        // Add more assertions if necessary
    }

}
