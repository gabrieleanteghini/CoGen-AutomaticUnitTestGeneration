package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

public class andUserNumberLessThanOrEqualToTest {

    private AppointmentExample example;

    @Before
    public void setUp() {
        example = new AppointmentExample();
    }

    @Test
    public void testAndUserNumberLessThanOrEqualTo() {
        Integer value = 10;
        Criteria criteria = example.andUserNumberLessThanOrEqualTo(value);
        assertNotNull(criteria);
        
        // Add your assertions here
        // For example:
        // assertEquals("user_number <=", value, criteria.getSomeProperty());
    }

}
