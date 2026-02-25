package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andIdLessThanTest {

    @Test
    public void testAndIdLessThan() {
        AppointmentExample.Criteria criteria = new AppointmentExample.Criteria();
        Integer value = 5;
        AppointmentExample.Criteria result = criteria.andIdLessThan(value);
        assertNotNull(result);
        assertEquals(value, result.getValue());
        assertEquals("id <", result.getOperation());
        assertEquals("id", result.getProperty());
    }
}
