package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserNumberEqualToTest {
    private AppointmentExample example;
    
    @Before
    public void setUp() {
        example = new AppointmentExample();
    }
    
    @Test
    public void testAndUserNumberEqualTo() {
        Criteria result = example.andUserNumberEqualTo(10);
        // Assertions
        assertNotNull(result);
        assertEquals("user_number =", result.getCriterion());
        assertEquals(10, result.getValue());
        assertEquals("userNumber", result.getField());
    }
}
