package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andBookIdNotEqualToTest {

    private AppointmentExample example;

    @Before
    public void setUp() {
        example = new AppointmentExample();
    }

    @Test
    public void testAndBookIdNotEqualTo() {
        Criteria result = example.andBookIdNotEqualTo(1);

        assertNotNull(result, "Result should not be null");
        // Add more assertions for the expected behavior of the method
    }
}
