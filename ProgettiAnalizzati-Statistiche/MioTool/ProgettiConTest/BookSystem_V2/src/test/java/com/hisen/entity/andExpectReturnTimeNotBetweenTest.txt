package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.Date;

public class andExpectReturnTimeNotBetweenTest {

    private AppointmentExample example;

    @Before
    public void setUp() {
        example = new AppointmentExample();
    }

    @Test
    public void testAndExpectReturnTimeNotBetween() {
        Date value1 = new Date(); // replace with your desired value
        Date value2 = new Date(); // replace with your desired value

        AppointmentExample.Criteria result = example.andExpectReturnTimeNotBetween(value1, value2);

        assertSame(example, result);
        // add any additional assertions
    }

    @Test
    public void testAndExpectReturnTimeNotBetween_WithNullValues() {
        Date value1 = null;
        Date value2 = null;

        AppointmentExample.Criteria result = example.andExpectReturnTimeNotBetween(value1, value2);

        assertSame(example, result);
        // add any additional assertions
    }

    @Test
    public void testAndExpectReturnTimeNotBetween_WithEqualValues() {
        Date value1 = new Date();
        Date value2 = new Date(value1.getTime());

        AppointmentExample.Criteria result = example.andExpectReturnTimeNotBetween(value1, value2);

        assertSame(example, result);
        // add any additional assertions
    }

    @Test
    public void testAndExpectReturnTimeNotBetween_WithValidValues() {
        Date value1 = new Date(); // replace with your desired value
        Date value2 = new Date(); // replace with your desired value

        AppointmentExample.Criteria result = example.andExpectReturnTimeNotBetween(value1, value2);

        assertSame(example, result);
        // add any additional assertions
    }
}
