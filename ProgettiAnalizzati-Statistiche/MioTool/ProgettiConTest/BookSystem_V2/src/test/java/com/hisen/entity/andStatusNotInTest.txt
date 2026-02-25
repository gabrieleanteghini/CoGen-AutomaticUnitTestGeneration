package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.Arrays;
import java.util.List;

public class andStatusNotInTest {

    private AppointmentExample appointmentExample;

    @Before
    public void setUp() {
        appointmentExample = new AppointmentExample();
    }

    @Test
    public void andStatusNotIn_ShouldReturnThisInstance() {
        List<Integer> values = Arrays.asList(1, 2, 3);
        Criteria result = appointmentExample.andStatusNotIn(values);
        assertSame(appointmentExample, result);
    }

    @Test
    public void andStatusNotIn_ShouldSetStatusNotInCriterion() {
        List<Integer> values = Arrays.asList(1, 2, 3);
        Criteria result = appointmentExample.andStatusNotIn(values);
        // assuming there is a method addCriterion with the same signature as in the original code
        // you can replace it with the appropriate method if needed
        assertEquals("status not in", result.getCriterion());
        assertEquals(values, result.getValues());
        assertEquals("status", result.getField());
    }

}
