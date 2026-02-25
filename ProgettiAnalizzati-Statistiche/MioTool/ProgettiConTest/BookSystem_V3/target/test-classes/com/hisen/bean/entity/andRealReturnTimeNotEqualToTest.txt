package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andRealReturnTimeNotEqualToTest {
    private AppointmentExample example;

    @Before
    public void setUp() {
        example = new AppointmentExample();
    }

    @Test
    public void testAndRealReturnTimeNotEqualTo() {
        Date value = new Date(); // Replace this with the value you want to test

        Criteria result = example.andRealReturnTimeNotEqualTo(value);

        assertNotNull(result);
        // Add your additional assertions here
    }
}
