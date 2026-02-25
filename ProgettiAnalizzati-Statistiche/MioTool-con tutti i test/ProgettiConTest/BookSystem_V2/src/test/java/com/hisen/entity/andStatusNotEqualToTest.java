package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andStatusNotEqualToTest {

    @Test
    public void testAndStatusNotEqualTo() {
        AppointmentExample example = new AppointmentExample();
        Criteria result = example.andStatusNotEqualTo(10);
        assertSame(example, result);
    }
}
