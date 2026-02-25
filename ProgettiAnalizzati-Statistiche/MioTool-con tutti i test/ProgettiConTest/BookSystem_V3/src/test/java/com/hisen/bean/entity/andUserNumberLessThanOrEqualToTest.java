package com.hisen.bean.entity;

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
        Criteria criteria = example.andUserNumberLessThanOrEqualTo(10);
        assertNotNull(criteria);
        // Add additional assertions if needed
    }

}
