package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andAppointmentTimeEqualToTest {

    private AppointmentExample example;

    @Before
    public void setUp() {
        example = new AppointmentExample();
    }

    @Test
    public void testAndAppointmentTimeEqualTo() {
        Date value = new Date(); // replace with desired value

        Criteria result = example.andAppointmentTimeEqualTo(value);

        // add assertions here
        // example: assertEquals(expectedValue, result.getXXX());
    }

}
