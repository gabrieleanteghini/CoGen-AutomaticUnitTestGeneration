package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.Date;

public class andExpectReturnTimeGreaterThanTest {

    private AppointmentExample example;

    @Before
    public void setUp() {
        example = new AppointmentExample();
    }

    @Test
    public void testAndExpectReturnTimeGreaterThan() {
        Date value = new Date();

        Criteria result = example.andExpectReturnTimeGreaterThan(value);

        assertNotNull(result);
        assertEquals(example, result);
    }

    @Test
    public void testAndExpectReturnTimeGreaterThan_withNullDate() {
        Date value = null;

        assertThrows(IllegalArgumentException.class, () -> {
            example.andExpectReturnTimeGreaterThan(value);
        });
    }

    @Test
    public void testAndExpectReturnTimeGreaterThan_withFutureDate() {
        Date value = new Date(System.currentTimeMillis() + 86400000L); // add one day

        Criteria result = example.andExpectReturnTimeGreaterThan(value);

        assertNotNull(result);
        assertEquals(example, result);
    }
}
