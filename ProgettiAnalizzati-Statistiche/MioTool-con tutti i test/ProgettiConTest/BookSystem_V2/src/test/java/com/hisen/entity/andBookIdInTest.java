package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class andBookIdInTest {

    private AppointmentExample example;

    @Before
    public void setUp() {
        example = new AppointmentExample();
    }

    @Test
    public void testAndBookIdIn() {
        List<Integer> values = Arrays.asList(1, 2, 3);
        AppointmentExample.Criteria result = example.andBookIdIn(values);
        
        assertNotNull(result);
        // Add your assertions for the expected behavior of the method here
    }
}
