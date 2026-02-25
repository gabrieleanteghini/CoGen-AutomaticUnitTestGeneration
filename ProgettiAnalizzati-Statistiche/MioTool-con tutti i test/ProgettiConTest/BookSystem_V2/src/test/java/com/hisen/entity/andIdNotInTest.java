package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andIdNotInTest {

    @Test
    public void testAndIdNotIn() {
        AppointmentExample example = new AppointmentExample();

        List<Integer> values = new ArrayList<>();
        values.add(1);
        values.add(2);
        values.add(3);

        Criteria result = example.andIdNotIn(values);

        assertNotNull(result);
    }

    @Test
    public void testAndIdNotIn_NullValues() {
        AppointmentExample example = new AppointmentExample();

        Criteria result = example.andIdNotIn(null);

        assertNotNull(result);
    }

    @Test
    public void testAndIdNotIn_EmptyValues() {
        AppointmentExample example = new AppointmentExample();

        List<Integer> values = new ArrayList<>();

        Criteria result = example.andIdNotIn(values);

        assertNotNull(result);
    }
}
