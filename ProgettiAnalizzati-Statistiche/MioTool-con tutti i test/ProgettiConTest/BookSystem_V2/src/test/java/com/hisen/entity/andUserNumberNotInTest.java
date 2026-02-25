package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class andUserNumberNotInTest {

    @Test
    public void testAndUserNumberNotIn() {
        AppointmentExample.Criteria criteria = new AppointmentExample.Criteria();
        List<Integer> values = Arrays.asList(1, 2, 3);
        AppointmentExample.Criteria result = criteria.andUserNumberNotIn(values);
        assertNotNull(result);
        // Add your assertions here
        // For example:
        // assertEquals(expectedValue, result.getSomeProperty());
    }
}
