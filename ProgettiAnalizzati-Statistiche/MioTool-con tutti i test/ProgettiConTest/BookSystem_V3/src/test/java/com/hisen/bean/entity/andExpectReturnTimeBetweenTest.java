package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.Date;

public class andExpectReturnTimeBetweenTest {

    private AppointmentExample appointmentExample;

    @Before
    public void setUp() {
        appointmentExample = new AppointmentExample();
    }

    @Test
    public void testAndExpectReturnTimeBetween() {
        Date value1 = new Date(2021, 3, 1);
        Date value2 = new Date(2021, 3, 5);

        Criteria result = appointmentExample.andExpectReturnTimeBetween(value1, value2);

        assertNotNull(result);
        assertEquals("expect_return_time between", result.getCriterion());
        assertEquals(value1, result.getValue1());
        assertEquals(value2, result.getValue2());
        assertEquals("expectReturnTime", result.getProperty());
    }

}
