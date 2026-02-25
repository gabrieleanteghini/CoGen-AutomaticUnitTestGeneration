package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andBookIdIsNullTest {

    private AppointmentExample example;

    @Before
    public void setUp() {
        example = new AppointmentExample();
    }

    @Test
    public void testAndBookIdIsNull() {
        Criteria result = example.andBookIdIsNull();
        assertNotNull(result);
        
        // Add additional assertions here if necessary
    }
}
