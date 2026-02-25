package com.hisen.bean.entity;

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
    public void testExpectReturnTimeGreaterThan() {
        Date value = new Date();
        Criteria result = example.andExpectReturnTimeGreaterThan(value);
        assertNotNull(result);
    }

    @Test
    public void testExpectReturnTimeGreaterThan_NullValue() {
        Date value = null;
        Criteria result = example.andExpectReturnTimeGreaterThan(value);
        assertNotNull(result);
    }

    @Test
    public void testExpectReturnTimeGreaterThan_SameValue() {
        Date value = new Date();
        Criteria result = example.andExpectReturnTimeGreaterThan(value);
        assertNotNull(result);
    }

    @Test
    public void testExpectReturnTimeGreaterThan_LaterValue() {
        Date value = new Date();
        value.setTime(value.getTime() + 1000); // Adding 1 second
        Criteria result = example.andExpectReturnTimeGreaterThan(value);
        assertNotNull(result);
    }

    @Test
    public void testExpectReturnTimeGreaterThan_EarlierValue() {
        Date value = new Date();
        value.setTime(value.getTime() - 1000); // Subtracting 1 second
        Criteria result = example.andExpectReturnTimeGreaterThan(value);
        assertNotNull(result);
    }
}
