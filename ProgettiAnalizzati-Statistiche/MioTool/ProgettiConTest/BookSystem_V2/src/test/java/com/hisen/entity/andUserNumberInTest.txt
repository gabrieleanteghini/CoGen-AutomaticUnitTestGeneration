package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;

public class andUserNumberInTest {

    @Test
    public void testAndUserNumberIn() {
        AppointmentExample example = new AppointmentExample();

        List<Integer> values = new ArrayList<>();
        values.add(1);
        values.add(2);
        values.add(3);

        Criteria criteria = example.andUserNumberIn(values);

        assertNotNull(criteria);
        assertEquals("user_number in", criteria.getCondition());
        assertSame(values, criteria.getValue());
        assertEquals("userNumber", criteria.getProperty());
        assertSame(example, criteria.getParent());
    }

    @Test
    public void testAndUserNumberInWithValueNull() {
        AppointmentExample example = new AppointmentExample();

        // Test with null values list
        assertThrows(NullPointerException.class, () -> {
            example.andUserNumberIn(null);
        });
    }

    @Test
    public void testAndUserNumberInWithEmptyValueList() {
        AppointmentExample example = new AppointmentExample();

        List<Integer> values = Arrays.asList();

        // Test with empty values list
        assertThrows(IllegalArgumentException.class, () -> {
            example.andUserNumberIn(values);
        });
    }

    @Test
    public void testAndUserNumberInWithValueList() {
        AppointmentExample example = new AppointmentExample();

        List<Integer> values = Arrays.asList(1, 2, 3);

        // Test with valid values list
        Criteria criteria = example.andUserNumberIn(values);

        assertNotNull(criteria);
        assertEquals("user_number in", criteria.getCondition());
        assertSame(values, criteria.getValue());
        assertEquals("userNumber", criteria.getProperty());
        assertSame(example, criteria.getParent());
    }

    @Test
    public void testAndUserNumberInWithValueListContainingNull() {
        AppointmentExample example = new AppointmentExample();

        List<Integer> values = Arrays.asList(1, null, 3);

        // Test with values list containing null
        Criteria criteria = example.andUserNumberIn(values);

        assertNotNull(criteria);
        assertEquals("user_number in", criteria.getCondition());
        assertSame(values, criteria.getValue());
        assertEquals("userNumber", criteria.getProperty());
        assertSame(example, criteria.getParent());
    }
}
