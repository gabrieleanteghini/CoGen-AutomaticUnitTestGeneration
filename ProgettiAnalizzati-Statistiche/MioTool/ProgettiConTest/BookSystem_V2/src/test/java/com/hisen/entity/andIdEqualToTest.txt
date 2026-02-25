package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andIdEqualToTest {

    @Test
    public void testAndIdEqualTo() {
        AppointmentExample example = new AppointmentExample();

        Criteria result = example.andIdEqualTo(5);

        // Add your assertions here
        // For example:
        // assertEquals(expectedValue, result.methodInvocation());
    }
}
