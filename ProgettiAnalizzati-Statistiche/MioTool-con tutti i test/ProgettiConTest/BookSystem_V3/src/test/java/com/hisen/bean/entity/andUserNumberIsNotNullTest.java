package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserNumberIsNotNullTest {

    private AppointmentExample example;

    @Before
    public void setUp() {
        example = new AppointmentExample();
    }

    @Test
    public void testAndUserNumberIsNotNull() {
        Criteria criteria = example.andUserNumberIsNotNull();
        assertNotNull(criteria);
        // Add more assertions if necessary
    }
}
