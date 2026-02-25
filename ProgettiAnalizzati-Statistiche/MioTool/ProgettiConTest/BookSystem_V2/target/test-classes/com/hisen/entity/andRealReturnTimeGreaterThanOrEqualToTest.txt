package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.Date;

public class andRealReturnTimeGreaterThanOrEqualToTest {

    private AppointmentExample example;

    @Before
    public void setUp() {
        example = new AppointmentExample();
    }

    @Test
    public void testAndRealReturnTimeGreaterThanOrEqualTo() {
        Date value = new Date();

        Criteria result = example.andRealReturnTimeGreaterThanOrEqualTo(value);

        assertNotNull(result);
        // Add additional assertions if necessary
    }
}
