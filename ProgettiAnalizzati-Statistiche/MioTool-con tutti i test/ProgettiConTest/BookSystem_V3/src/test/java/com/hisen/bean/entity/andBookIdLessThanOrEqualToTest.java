package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andBookIdLessThanOrEqualToTest {

    private AppointmentExample example;

    @Before
    public void setUp() {
        example = new AppointmentExample();
    }

    @Test
    public void testAndBookIdLessThanOrEqualTo() {
        Criteria criteria = example.andBookIdLessThanOrEqualTo(10);
        assertNotNull(criteria);
        // Add your assertions here
    }
}
