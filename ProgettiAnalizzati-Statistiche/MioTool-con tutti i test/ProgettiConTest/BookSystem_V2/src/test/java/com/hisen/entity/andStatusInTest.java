package com.hisen.entity;

// Appropriate import statements

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class andStatusInTest {
    @Test
    public void testAndStatusIn() {
        AppointmentExample example = new AppointmentExample();
        Criteria criteria = example.andStatusIn(List.of(1, 2, 3));
        // Add assertions here to validate the behavior of the method
        // For example:
        assertNotNull(criteria);
        // Add more assertions as needed
    }
}
