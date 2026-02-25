package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Before;
import org.junit.jupiter.api.Test;

public class andIdIsNullTest {
    private AppointmentExample example;

    @Before
    public void setUp() {
        example = new AppointmentExample();
    }

    @Test
    public void testAndIdIsNull() {
        Criteria criteria = example.andIdIsNull();
        assertNotNull(criteria);
        // Additional assertions here based on the behavior you expect from andIdIsNull() method
        // ...
    }
}
